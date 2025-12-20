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

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.quic.QuicStreamChannel;

import java.net.SocketAddress;

/**
 * Represents a WebTransport session over HTTP/3.
 * A session is established after a successful HTTP/3 CONNECT request.
 */
public interface WebTransportSession {

    /**
     * Returns the remote address of this session.
     *
     * @return the remote address
     */
    SocketAddress remoteAddress();

    /**
     * Returns the local address of this session.
     *
     * @return the local address
     */
    SocketAddress localAddress();

    /**
     * Creates a new bidirectional stream.
     *
     * @return a future that will be notified when the stream is created
     */
    ChannelFuture createBidirectionalStream();

    /**
     * Creates a new bidirectional stream with the specified promise.
     *
     * @param promise the promise to be notified when the stream is created
     * @return a future that will be notified when the stream is created
     */
    ChannelFuture createBidirectionalStream(ChannelPromise promise);

    /**
     * Creates a new unidirectional stream.
     *
     * @return a future that will be notified when the stream is created
     */
    ChannelFuture createUnidirectionalStream();

    /**
     * Creates a new unidirectional stream with the specified promise.
     *
     * @param promise the promise to be notified when the stream is created
     * @return a future that will be notified when the stream is created
     */
    ChannelFuture createUnidirectionalStream(ChannelPromise promise);

    /**
     * Sends a datagram over this session.
     *
     * @param datagram the datagram to send
     * @return a future that will be notified when the datagram is sent
     */
    ChannelFuture sendDatagram(WebTransportDatagram datagram);

    /**
     * Sends a datagram over this session with the specified promise.
     *
     * @param datagram the datagram to send
     * @param promise the promise to be notified when the datagram is sent
     * @return a future that will be notified when the datagram is sent
     */
    ChannelFuture sendDatagram(WebTransportDatagram datagram, ChannelPromise promise);

    /**
     * Closes this session.
     *
     * @return a future that will be notified when the session is closed
     */
    ChannelFuture close();

    /**
     * Closes this session with the specified promise.
     *
     * @param promise the promise to be notified when the session is closed
     * @return a future that will be notified when the session is closed
     */
    ChannelFuture close(ChannelPromise promise);

    /**
     * Checks if this session is closed.
     *
     * @return {@code true} if the session is closed, {@code false} otherwise
     */
    boolean isClosed();

    /**
     * Returns the observability context associated with this session.
     *
     * @return the observability context
     */
    WebTransportObservabilityContext observabilityContext();

    /**
     * Handles an incoming stream from the HTTP/3 request stream initializer.
     *
     * @param streamChannel the incoming stream channel
     */
    void handleIncomingStream(QuicStreamChannel streamChannel);
}
