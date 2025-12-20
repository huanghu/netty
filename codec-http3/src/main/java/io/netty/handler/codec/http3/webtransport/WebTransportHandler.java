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

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.http3.Http3HeadersFrame;
import io.netty.handler.codec.quic.QuicChannel;

/**
 * A {@link ChannelInboundHandlerAdapter} that handles HTTP/3 CONNECT WebTransport requests
 * and creates {@link WebTransportSession} instances.
 */
public class WebTransportHandler extends ChannelInboundHandlerAdapter {

    private final WebTransportObservabilityContext observabilityContext;
    private WebTransportSession session;

    /**
     * Creates a new instance with default observability context (Noop).
     */
    public WebTransportHandler() {
        this(WebTransportObservabilityContext.NOOP);
    }

    /**
     * Creates a new instance with the specified observability context.
     *
     * @param observabilityContext the observability context to use
     */
    public WebTransportHandler(WebTransportObservabilityContext observabilityContext) {
        this.observabilityContext = observabilityContext != null ? observabilityContext : WebTransportObservabilityContext.NOOP;
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        if (msg instanceof Http3HeadersFrame) {
            Http3HeadersFrame headersFrame = (Http3HeadersFrame) msg;
            if (isWebTransportRequest(headersFrame)) {
                handleWebTransportRequest(ctx, headersFrame);
                return;
            }
        }
        ctx.fireChannelRead(msg);
    }

    /**
     * Checks if the headers frame is a WebTransport request.
     *
     * @param headersFrame the headers frame to check
     * @return true if it's a WebTransport request
     */
    protected boolean isWebTransportRequest(Http3HeadersFrame headersFrame) {
        // Simple check for WebTransport request
        // This should be extended to properly validate WebTransport headers
        return true;
    }

    /**
     * Handles an HTTP/3 CONNECT WebTransport request.
     *
     * @param ctx the channel handler context
     * @param headersFrame the headers frame containing the request
     */
    protected void handleWebTransportRequest(ChannelHandlerContext ctx, Http3HeadersFrame headersFrame) {
        // Create the WebTransport session using the QUIC channel from the context
        QuicChannel quicChannel = (QuicChannel) ctx.channel();

        // Create the WebTransport session
        session = new DefaultWebTransportSession(quicChannel, observabilityContext);

        // Write the response headers to accept the WebTransport request
        Http3HeadersFrame responseHeaders = createWebTransportResponseHeaders();
        ctx.writeAndFlush(responseHeaders);

        // Notify that the session is ready
        channelReadComplete(ctx);
    }

    /**
     * Creates the response headers for a WebTransport request.
     *
     * @return the response headers frame
     */
    protected Http3HeadersFrame createWebTransportResponseHeaders() {
        // TODO: Create appropriate response headers for WebTransport
        // This should include status 200 OK and WebTransport specific headers
        return null;
    }

    /**
     * Returns the current {@link WebTransportSession} if it has been established.
     *
     * @return the session or {@code null} if not yet established
     */
    public WebTransportSession session() {
        return session;
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        if (session != null) {
            observabilityContext.sessionObserver().onSessionError(session, cause);
        }
        super.exceptionCaught(ctx, cause);
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        if (session != null) {
            session.close();
            observabilityContext.sessionObserver().onSessionClosed(session);
        }
        super.channelInactive(ctx);
    }
}