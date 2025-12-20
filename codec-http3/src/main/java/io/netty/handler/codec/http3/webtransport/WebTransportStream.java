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
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.quic.QuicStreamChannel;

/**
 * Represents a WebTransport stream.
 * Streams can be either bidirectional or unidirectional.
 */
public interface WebTransportStream extends Channel {

    /**
     * Checks if this stream is bidirectional.
     *
     * @return {@code true} if the stream is bidirectional
     */
    boolean isBidirectional();

    /**
     * Checks if this stream is unidirectional.
     *
     * @return {@code true} if the stream is unidirectional
     */
    boolean isUnidirectional();

    /**
     * Writes the given data to the stream and closes it.
     *
     * @param data the data to write
     * @return a future that will be notified when the write and close operations complete
     */
    ChannelFuture writeAndClose(ByteBuf data);

    /**
     * Writes the given data to the stream and closes it with the specified promise.
     *
     * @param data the data to write
     * @param promise the promise to be notified when the write and close operations complete
     * @return a future that will be notified when the write and close operations complete
     */
    ChannelFuture writeAndClose(ByteBuf data, ChannelPromise promise);

    /**
     * Returns the underlying QUIC stream channel.
     *
     * @return the underlying QUIC stream channel
     */
    QuicStreamChannel unwrap();
}
