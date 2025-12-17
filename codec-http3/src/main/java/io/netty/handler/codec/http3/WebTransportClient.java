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
package io.netty.handler.codec.http3;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;

import java.util.concurrent.TimeUnit;

/**
 * WebTransport客户端，用于连接WebTransport服务器。
 */
public class WebTransportClient {

    private final String host;
    private final int port;
    private final SslContext sslContext;
    private final WebTransportObserver observer;

    private Channel channel;
    private WebTransportSession session;

    public WebTransportClient(String host, int port) throws Exception {
        this(host, port, null);
    }

    public WebTransportClient(String host, int port, WebTransportObserver observer) throws Exception {
        this.host = host;
        this.port = port;
        this.observer = observer != null ? observer : NoopWebTransportObserver.INSTANCE;
        this.sslContext = createSslContext();
    }

    /**
     * 连接到WebTransport服务器。
     * @return 连接成功的ChannelFuture
     */
    public ChannelFuture connect() {
        EventLoopGroup group = new NioEventLoopGroup();
        try {
            Bootstrap b = new Bootstrap();
            b.group(group)
             .channel(NioSocketChannel.class)
             .option(ChannelOption.TCP_NODELAY, true)
             .handler(new WebTransportChannelInitializer(sslContext, observer));

            ChannelFuture future = b.connect(host, port).sync();
            channel = future.channel();
            // 等待会话建立
            session = WebTransportSessionProvider.getSession(channel);
            return future;
        } catch (Exception e) {
            group.shutdownGracefully();
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取当前WebTransport会话。
     * @return WebTransportSession实例
     */
    public WebTransportSession getSession() {
        return session;
    }

    /**
     * 关闭客户端连接。
     */
    public void close() {
        if (channel != null) {
            channel.close().syncUninterruptibly();
        }
    }

    private SslContext createSslContext() throws Exception {
        return SslContextBuilder.forClient()
                .trustManager(InsecureTrustManagerFactory.INSTANCE)
                .build();
    }
}