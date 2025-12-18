/*
 * Copyright 2025 The Netty Project
 *
 * The Netty Project licenses this file to you under the Apache License,
 * version 2.0 (the "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at:
 *
 *   https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */
package io.netty.handler.codec.http3;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.quic.QuicChannel;
import io.netty.handler.codec.quic.QuicStreamChannel;
import io.netty.handler.codec.quic.QuicStreamType;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * {@link WebTransportSession} 的默认实现。
 */
public final class DefaultWebTransportSession implements WebTransportSession {

    private final String sessionId;
    private final Channel channel;
    private final WebTransportObserver observer;
    private final AtomicBoolean closed = new AtomicBoolean(false);

    /**
     * 创建一个新的 {@link DefaultWebTransportSession} 实例。
     *
     * @param sessionId 会话 ID
     * @param channel 底层 Channel
     * @param observer 可观测性钩子
     */
    public DefaultWebTransportSession(String sessionId, Channel channel, WebTransportObserver observer) {
        this.sessionId = sessionId;
        this.channel = channel;
        this.observer = observer != null ? observer : NoopWebTransportObserver.INSTANCE;
        this.observer.onSessionCreated(sessionId);
    }

    @Override
    public String sessionId() {
        return sessionId;
    }

    @Override
    public Channel channel() {
        return channel;
    }

    @Override
    public WebTransportObserver observer() {
        return observer;
    }

    @Override
    public ChannelFuture createBidirectionalStream() {
        if (isClosed()) {
            return channel.newFailedFuture(new IllegalStateException("Session is closed"));
        }

        final ChannelPromise promise = channel.newPromise();
        QuicChannel quicChannel = (QuicChannel) channel;

        quicChannel.createStream(QuicStreamType.BIDIRECTIONAL, new Http3RequestStreamInitializer() {
            @Override
            protected void initRequestStream(QuicStreamChannel ch) {
                WebTransportStream stream = new DefaultWebTransportStream(
                        sessionId, ch, observer);
                promise.setSuccess(null);
            }
        }).addListener(future -> {
            if (!future.isSuccess()) {
                promise.setFailure(future.cause());
                observer.onError(sessionId, future.cause());
            }
        });

        return promise;
    }

    @Override
    public ChannelFuture createUnidirectionalStream() {
        if (isClosed()) {
            return channel.newFailedFuture(new IllegalStateException("Session is closed"));
        }

        final ChannelPromise promise = channel.newPromise();
        QuicChannel quicChannel = (QuicChannel) channel;

        quicChannel.createStream(QuicStreamType.UNIDIRECTIONAL, new Http3RequestStreamInitializer() {
            @Override
            protected void initRequestStream(QuicStreamChannel ch) {
                WebTransportStream stream = new DefaultWebTransportStream(
                        sessionId, ch, observer);
                promise.setSuccess(null);
            }
        }).addListener(future -> {
            if (!future.isSuccess()) {
                promise.setFailure(future.cause());
                observer.onError(sessionId, future.cause());
            }
        });

        return promise;
    }

    @Override
    public ChannelFuture sendDatagram(ByteBuf data) {
        if (isClosed()) {
            return channel.newFailedFuture(new IllegalStateException("Session is closed"));
        }

        // 简化实现：使用 Channel 发送数据报
        ChannelFuture future = channel.writeAndFlush(data);

        future.addListener(f -> {
            if (f.isSuccess()) {
                observer.onDatagramWritten(sessionId, data.readableBytes());
            } else {
                observer.onError(sessionId, f.cause());
            }
        });

        return future;
    }

    @Override
    public ChannelFuture close() {
        if (closed.compareAndSet(false, true)) {
            observer.onSessionClosed(sessionId);
            return channel.close();
        }
        return channel.newSucceededFuture();
    }

    @Override
    public boolean isClosed() {
        return closed.get() || !channel.isActive();
    }
}
