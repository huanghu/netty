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

import java.util.UUID;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.AsciiString;

/**
 * WebTransport 会话的处理器，负责处理 HTTP/3 CONNECT 请求并建立 WebTransport 会话。
 */
public class WebTransportHandler extends ChannelInboundHandlerAdapter {

    private static final AsciiString WEB_TRANSPORT = AsciiString.cached("webtransport");
    private static final AsciiString WEB_TRANSPORT_VERSION = AsciiString.cached("webtransport-http3-draft02");

    private final WebTransportObserver observer;

    /**
     * 创建一个新的 {@link WebTransportHandler} 实例，使用默认的空实现可观测性钩子。
     */
    public WebTransportHandler() {
        this(NoopWebTransportObserver.INSTANCE);
    }

    /**
     * 创建一个新的 {@link WebTransportHandler} 实例，使用指定的可观测性钩子。
     *
     * @param observer 可观测性钩子
     */
    public WebTransportHandler(WebTransportObserver observer) {
        this.observer = observer != null ? observer : NoopWebTransportObserver.INSTANCE;
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        if (msg instanceof HttpRequest) {
            HttpRequest request = (HttpRequest) msg;
            if (isWebTransportConnect(request)) {
                handleWebTransportConnect(ctx, request);
                return;
            }
        }
        // 不是 WebTransport CONNECT 请求，传递给下一个处理器
        ctx.fireChannelRead(msg);
    }

    /**
     * 检查请求是否是 WebTransport CONNECT 请求。
     *
     * @param request HTTP 请求
     * @return 如果是 WebTransport CONNECT 请求，则返回 true，否则返回 false
     */
    private boolean isWebTransportConnect(HttpRequest request) {
        return request.method() == HttpMethod.CONNECT &&
                request.headers().contains("protocol") &&
                WEB_TRANSPORT.contentEqualsIgnoreCase(
                        request.headers().get("protocol")) &&
                request.headers().contains("sec-webtransport-version") &&
                WEB_TRANSPORT_VERSION.contentEqualsIgnoreCase(
                        request.headers().get("sec-webtransport-version"));
    }

    /**
     * 处理 WebTransport CONNECT 请求。
     *
     * @param ctx ChannelHandlerContext
     * @param request HTTP 请求
     */
    private void handleWebTransportConnect(ChannelHandlerContext ctx, HttpRequest request) {
        // 生成唯一的会话 ID
        String sessionId = UUID.randomUUID().toString();

        // 创建 WebTransport 会话
        WebTransportSession session = new DefaultWebTransportSession(sessionId, ctx.channel(), observer);

        // 将会话绑定到 Channel
        ctx.channel().attr(WebTransportSession.SESSION_KEY).set(session);

        // 发送 2xx 响应表示会话已建立
        // 注意：这里需要使用 HTTP/3 特定的响应格式
        // 简化实现：直接发送 200 OK 响应
        io.netty.handler.codec.http.DefaultFullHttpResponse response = 
                new io.netty.handler.codec.http.DefaultFullHttpResponse(
                        io.netty.handler.codec.http.HttpVersion.HTTP_1_1, 
                        HttpResponseStatus.OK);

        ctx.writeAndFlush(response);

        observer.onSessionCreated(sessionId);
    }
}