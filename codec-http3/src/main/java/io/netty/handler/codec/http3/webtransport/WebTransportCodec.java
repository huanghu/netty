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

import io.netty.channel.ChannelInitializer;
import io.netty.handler.codec.quic.QuicChannel;

/**
 * A codec that sets up the necessary handlers for WebTransport over HTTP/3.
 */
public class WebTransportCodec extends ChannelInitializer<QuicChannel> {

    private final WebTransportObservabilityContext observabilityContext;

    /**
     * Creates a new instance with default observability context (Noop).
     */
    public WebTransportCodec() {
        this(WebTransportObservabilityContext.NOOP);
    }

    /**
     * Creates a new instance with the specified observability context.
     *
     * @param observabilityContext the observability context to use
     */
    public WebTransportCodec(WebTransportObservabilityContext observabilityContext) {
        this.observabilityContext = observabilityContext != null ? observabilityContext : WebTransportObservabilityContext.NOOP;
    }

    @Override
    protected void initChannel(QuicChannel ch) throws Exception {
        // Add WebTransport handler
        final WebTransportHandler webTransportHandler = new WebTransportHandler(observabilityContext);
        ch.pipeline().addLast(webTransportHandler);
    }
}