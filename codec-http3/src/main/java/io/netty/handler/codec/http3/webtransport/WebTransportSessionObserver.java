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

/**
 * WebTransport 会话观测器接口，用于观测会话的生命周期和关键事件。
 */
public interface WebTransportSessionObserver {

    /**
     * 会话已建立时调用。
     *
     * @param session 已建立的会话
     */
    void onSessionEstablished(WebTransportSession session);

    /**
     * 会话即将关闭时调用。
     *
     * @param session 即将关闭的会话
     */
    void onSessionClosing(WebTransportSession session);

    /**
     * 会话已关闭时调用。
     *
     * @param session 已关闭的会话
     */
    void onSessionClosed(WebTransportSession session);

    /**
     * 会话发生错误时调用。
     *
     * @param session 发生错误的会话
     * @param cause 错误原因
     */
    void onSessionError(WebTransportSession session, Throwable cause);

    /**
     * 默认的 Noop 实现。
     */
    WebTransportSessionObserver NOOP = new WebTransportSessionObserver() {
        @Override
        public void onSessionEstablished(WebTransportSession session) {
            // No-op
        }

        @Override
        public void onSessionClosing(WebTransportSession session) {
            // No-op
        }

        @Override
        public void onSessionClosed(WebTransportSession session) {
            // No-op
        }

        @Override
        public void onSessionError(WebTransportSession session, Throwable cause) {
            // No-op
        }
    };
}
