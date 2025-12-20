/*
 * Copyright 2024 The Netty Project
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
package io.netty.handler.codec.http3.webtransport;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPromise;
import java.net.SocketAddress;
import io.netty.handler.codec.quic.QuicChannel;
import io.netty.handler.codec.quic.QuicStreamChannel;
import io.netty.handler.codec.quic.QuicStreamChannelBootstrap;
import io.netty.handler.codec.quic.QuicStreamType;

/**
 * WebTransportSession 接口的默认实现。
 */
public class DefaultWebTransportSession implements WebTransportSession {

    private final QuicChannel quicChannel;
    private final WebTransportObservabilityContext observability;
    private volatile boolean closed;

    /**
     * 创建一个新的 DefaultWebTransportSession 实例。
     *
     * @param quicChannel 底层的 QUIC 通道
     * @param observability 可观测性上下文
     */
    public DefaultWebTransportSession(QuicChannel quicChannel, WebTransportObservabilityContext observability) {
        this.quicChannel = quicChannel;
        this.observability = observability != null ? observability : WebTransportObservabilityContext.NOOP;
        this.closed = false;

        // 通知观测器会话已建立
        this.observability.sessionObserver().onSessionEstablished(this);
    }

    @Override
    public ChannelFuture createBidirectionalStream() {
        return createBidirectionalStream(quicChannel.newPromise());
    }

    @Override
    public ChannelFuture createBidirectionalStream(ChannelPromise promise) {
        return (ChannelFuture) quicChannel.newStreamBootstrap()
                .type(QuicStreamType.BIDIRECTIONAL)
                .handler(new ChannelInitializer<QuicStreamChannel>() {
                    @Override
                    protected void initChannel(QuicStreamChannel ch) throws Exception {
                        // Add necessary handlers
                    }
                })
                .create((Promise<QuicStreamChannel>) promise)
                .addListener((ChannelFutureListener) future -> {
                    if (future.isSuccess()) {
                        QuicStreamChannel streamChannel = (QuicStreamChannel) future.channel();
                        DefaultWebTransportStream webTransportStream = new DefaultWebTransportStream(streamChannel, this, true);
                        observability.streamObserver().onStreamEstablished(webTransportStream);
                    } else {
                        observability.sessionObserver().onSessionError(this, future.cause());
                    }
                });
    }

    @Override
    public ChannelFuture createUnidirectionalStream() {
        return createUnidirectionalStream(quicChannel.newPromise());
    }

    @Override
    public ChannelFuture createUnidirectionalStream(ChannelPromise promise) {
        return (ChannelFuture) quicChannel.newStreamBootstrap()
                .type(QuicStreamType.UNIDIRECTIONAL)
                .handler(new ChannelInitializer<QuicStreamChannel>() {
                    @Override
                    protected void initChannel(QuicStreamChannel ch) throws Exception {
                        // Add necessary handlers
                    }
                })
                .create((Promise<QuicStreamChannel>) promise)
                .addListener((ChannelFutureListener) future -> {
                    if (future.isSuccess()) {
                        QuicStreamChannel streamChannel = (QuicStreamChannel) future.channel();
                        DefaultWebTransportStream webTransportStream = new DefaultWebTransportStream(streamChannel, this, false);
                        observability.streamObserver().onStreamEstablished(webTransportStream);
                    } else {
                        observability.sessionObserver().onSessionError(this, future.cause());
                    }
                });
    }

    @Override
    public ChannelFuture sendDatagram(WebTransportDatagram datagram) {
        return sendDatagram(datagram, quicChannel.newPromise());
    }

    @Override
    public ChannelFuture sendDatagram(WebTransportDatagram datagram, ChannelPromise promise) {
        if (isClosed()) {
            datagram.payload().release();
            promise.setFailure(new IllegalStateException("Session is closed"));
            return promise;
        }
        return quicChannel.writeAndFlush(datagram.payload(), promise);
    }

    @Override
    public SocketAddress remoteAddress() {
        return quicChannel.remoteAddress();
    }

    @Override
    public SocketAddress localAddress() {
        return quicChannel.localAddress();
    }

    @Override
    public ChannelFuture close() {
        return close(quicChannel.newPromise());
    }

    @Override
    public ChannelFuture close(ChannelPromise promise) {
        if (!closed) {
            closed = true;
            observability.sessionObserver().onSessionClosing(this);
            return quicChannel.close(promise)
                    .addListener((ChannelFutureListener) future -> {
                        observability.sessionObserver().onSessionClosed(this);
                    });
        }
        return quicChannel.newSucceededFuture();
    }

    @Override
    public WebTransportObservabilityContext observabilityContext() {
        return observability;
    }

    /**
     * Handles an incoming stream from the HTTP/3 request stream initializer.
     *
     * @param streamChannel the incoming stream channel
     */
    public void handleIncomingStream(QuicStreamChannel streamChannel) {
        // Assume bidirectional for incoming streams by default
        WebTransportStream stream = new DefaultWebTransportStream(streamChannel, this, true);
        observability.streamObserver().onStreamEstablished(stream);
        // Notify any registered stream listeners
        // This could be extended to support custom stream handling
    }

    @Override
    public boolean isClosed() {
        return closed;
    }



    /**
     * 获取底层的 QUIC 通道。
     *
     * @return 底层的 QUIC 通道
     */
    public QuicChannel quicChannel() {
        return quicChannel;
    }
}
