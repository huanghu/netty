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
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.channel.Channel.Unsafe;
import io.netty.handler.codec.quic.QuicStreamChannel;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;

/**
 * WebTransportStream 接口的默认实现，包装了一个 {@link QuicStreamChannel}。
 */
public class DefaultWebTransportStream implements WebTransportStream {

    private final QuicStreamChannel streamChannel;
    private final WebTransportSession session;
    private final boolean isBidirectional;

    /**
     * 创建一个新的 DefaultWebTransportStream 实例。
     *
     * @param streamChannel 底层的 QUIC 流通道
     * @param session 所属的 WebTransport 会话
     * @param isBidirectional 是否为双向流
     */
    public DefaultWebTransportStream(QuicStreamChannel streamChannel, WebTransportSession session, boolean isBidirectional) {
        this.streamChannel = streamChannel;
        this.session = session;
        this.isBidirectional = isBidirectional;
    }

    @Override
    public WebTransportSession session() {
        return session;
    }

    @Override
    public boolean isBidirectional() {
        return isBidirectional;
    }

    @Override
    public boolean isUnidirectional() {
        return !isBidirectional;
    }

    @Override
    public ChannelFuture writeAndClose(ByteBuf data) {
        return writeAndClose(data, streamChannel.newPromise());
    }

    @Override
    public ChannelFuture writeAndClose(ByteBuf data, ChannelPromise promise) {
        return streamChannel.writeAndFlush(data).addListener(future -> {
            if (future.isSuccess()) {
                streamChannel.close(promise);
            } else {
                promise.setFailure(future.cause());
            }
        });
    }

    @Override
    public QuicStreamChannel unwrap() {
        return streamChannel;
    }

    @Override
    public Unsafe unsafe() {
        return streamChannel.unsafe();
    }

    @Override
    public <T> Attribute<T> attr(AttributeKey<T> key) {
        return streamChannel.attr(key);
    }

    @Override
    public <T> boolean hasAttr(AttributeKey<T> key) {
        return streamChannel.hasAttr(key);
    }

    @Override
    public int compareTo(Channel o) {
        return streamChannel.compareTo(o);
    }

    // 委托所有 Channel 接口方法给底层的 QuicStreamChannel
    @Override
    public io.netty.channel.ChannelId id() {
        return streamChannel.id();
    }

    @Override
    public io.netty.channel.EventLoop eventLoop() {
        return streamChannel.eventLoop();
    }

    @Override
    public io.netty.channel.Channel parent() {
        return streamChannel.parent();
    }

    @Override
    public io.netty.channel.ChannelConfig config() {
        return streamChannel.config();
    }

    @Override
    public boolean isOpen() {
        return streamChannel.isOpen();
    }

    @Override
    public boolean isRegistered() {
        return streamChannel.isRegistered();
    }

    @Override
    public boolean isActive() {
        return streamChannel.isActive();
    }

    @Override
    public io.netty.channel.ChannelMetadata metadata() {
        return streamChannel.metadata();
    }

    @Override
    public io.netty.channel.ChannelFuture closeFuture() {
        return streamChannel.closeFuture();
    }

    @Override
    public io.netty.channel.ChannelPipeline pipeline() {
        return streamChannel.pipeline();
    }

    @Override
    public io.netty.buffer.ByteBufAllocator alloc() {
        return streamChannel.alloc();
    }

    @Override
    public io.netty.channel.ChannelFuture bind(java.net.SocketAddress localAddress) {
        return streamChannel.bind(localAddress);
    }

    @Override
    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress remoteAddress) {
        return streamChannel.connect(remoteAddress);
    }

    @Override
    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress remoteAddress, java.net.SocketAddress localAddress) {
        return streamChannel.connect(remoteAddress, localAddress);
    }

    @Override
    public io.netty.channel.ChannelFuture disconnect() {
        return streamChannel.disconnect();
    }

    @Override
    public io.netty.channel.ChannelFuture close() {
        return streamChannel.close();
    }

    @Override
    public io.netty.channel.ChannelFuture deregister() {
        return streamChannel.deregister();
    }

    @Override
    public io.netty.channel.ChannelFuture bind(java.net.SocketAddress localAddress, io.netty.channel.ChannelPromise promise) {
        return streamChannel.bind(localAddress, promise);
    }

    @Override
    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress remoteAddress, io.netty.channel.ChannelPromise promise) {
        return streamChannel.connect(remoteAddress, promise);
    }

    @Override
    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress remoteAddress, java.net.SocketAddress localAddress, io.netty.channel.ChannelPromise promise) {
        return streamChannel.connect(remoteAddress, localAddress, promise);
    }

    @Override
    public io.netty.channel.ChannelFuture disconnect(io.netty.channel.ChannelPromise promise) {
        return streamChannel.disconnect(promise);
    }

    @Override
    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise promise) {
        return streamChannel.close(promise);
    }

    @Override
    public io.netty.channel.ChannelFuture deregister(io.netty.channel.ChannelPromise promise) {
        return streamChannel.deregister(promise);
    }

    @Override
    public io.netty.channel.Channel read() {
        return streamChannel.read();
    }

    @Override
    public io.netty.channel.ChannelFuture write(Object msg) {
        return streamChannel.write(msg);
    }

    @Override
    public io.netty.channel.ChannelFuture write(Object msg, io.netty.channel.ChannelPromise promise) {
        return streamChannel.write(msg, promise);
    }

    @Override
    public io.netty.channel.Channel flush() {
        return streamChannel.flush();
    }

    @Override
    public io.netty.channel.ChannelFuture writeAndFlush(Object msg, io.netty.channel.ChannelPromise promise) {
        return streamChannel.writeAndFlush(msg, promise);
    }

    @Override
    public io.netty.channel.ChannelFuture writeAndFlush(Object msg) {
        return streamChannel.writeAndFlush(msg);
    }

    @Override
    public java.net.SocketAddress localAddress() {
        return streamChannel.localAddress();
    }

    @Override
    public java.net.SocketAddress remoteAddress() {
        return streamChannel.remoteAddress();
    }

    @Override
    public io.netty.channel.ChannelPromise newPromise() {
        return streamChannel.newPromise();
    }

    @Override
    public io.netty.channel.ChannelProgressivePromise newProgressivePromise() {
        return streamChannel.newProgressivePromise();
    }

    @Override
    public io.netty.channel.ChannelFuture newSucceededFuture() {
        return streamChannel.newSucceededFuture();
    }

    @Override
    public io.netty.channel.ChannelFuture newFailedFuture(Throwable cause) {
        return streamChannel.newFailedFuture(cause);
    }

    @Override
    public io.netty.channel.ChannelPromise voidPromise() {
        return streamChannel.voidPromise();
    }

    /**
     * 获取底层的 QUIC 流通道。
     *
     * @return 底层的 QUIC 流通道
     */
    public QuicStreamChannel quicStreamChannel() {
        return streamChannel;
    }
}
