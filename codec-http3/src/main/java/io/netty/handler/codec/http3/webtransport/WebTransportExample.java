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

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.handler.codec.quic.QuicServerCodecBuilder;
import io.netty.handler.codec.quic.QuicClientCodecBuilder;
import io.netty.handler.codec.quic.QuicSslContext;
import io.netty.handler.codec.quic.QuicSslContextBuilder;
import java.util.concurrent.TimeUnit;
import java.net.InetSocketAddress;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;

/**
 * Example demonstrating how to use WebTransport over HTTP/3.
 */
public class WebTransportExample {

    private static final int PORT = 4433;
    private static final String HOST = "localhost";

    public static void main(String[] args) throws Exception {
        // Start server
        startServer();
        
        // Connect client
        connectClient();
    }

    /**
     * Starts a WebTransport server.
     */
    public static void startServer() throws Exception {
        EventLoopGroup group = new NioEventLoopGroup();

        try {
            Bootstrap b = new Bootstrap();
            b.group(group)
             .channel(NioDatagramChannel.class)
             .handler(new QuicServerCodecBuilder()
                 .sslContext(createSslContext())
                 .maxIdleTimeout(5000, TimeUnit.MILLISECONDS)
                 .initialMaxData(10000000)
                 .initialMaxStreamDataBidirectionalLocal(1000000)
                 .initialMaxStreamDataBidirectionalRemote(1000000)
                 .initialMaxStreamsBidirectional(100)
                 .initialMaxStreamsUnidirectional(100)
                 .handler(new WebTransportCodec())
                 .build());

            // Bind and start to accept incoming connections.
            ChannelFuture f = b.bind(new InetSocketAddress(PORT)).sync();
            System.out.println("WebTransport server started on port " + PORT);

            // Wait until the server socket is closed.
            f.channel().closeFuture().sync();
        } finally {
            group.shutdownGracefully();
        }
    }

    /**
     * Connects a client to the WebTransport server.
     */
    public static void connectClient() throws Exception {
        EventLoopGroup group = new NioEventLoopGroup();

        try {
            Bootstrap b = new Bootstrap();
            b.group(group)
             .channel(NioDatagramChannel.class)
             .handler(new QuicClientCodecBuilder()
                 .sslContext(createSslContext())
                 .maxIdleTimeout(5000, TimeUnit.MILLISECONDS)
                 .initialMaxData(10000000)
                 .initialMaxStreamDataBidirectionalLocal(1000000)
                 .initialMaxStreamDataBidirectionalRemote(1000000)
                 .initialMaxStreamsBidirectional(100)
                 .initialMaxStreamsUnidirectional(100)
                 .handler(new WebTransportCodec())
                 .build());

            // Connect to the server
            ChannelFuture f = b.connect(HOST, PORT).sync();
            System.out.println("Client connected to " + HOST + ":" + PORT);

            // Wait until the connection is closed
            f.channel().closeFuture().sync();
        } finally {
            group.shutdownGracefully();
        }
    }

    /**
     * Creates a test SSL context for QUIC.
     *
     * @return the SSL context
     * @throws Exception if an error occurs
     */
    private static QuicSslContext createSslContext() throws Exception {
        // For testing purposes only - in production use proper certificates
        // This is a placeholder implementation
        throw new UnsupportedOperationException("SSL context creation not implemented for testing");
    }
}