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

/**
 * WebTransport 数据报观测器接口，用于观测数据报的发送和接收事件。
 */
public interface WebTransportDatagramObserver {

    /**
     * 数据报已接收时调用。
     *
     * @param session 接收数据报的会话
     * @param datagram 接收到的数据报
     */
    void onDatagramReceived(WebTransportSession session, WebTransportDatagram datagram);

    /**
     * 数据报已发送时调用。
     *
     * @param session 发送数据报的会话
     * @param datagram 发送的数据报
     */
    void onDatagramSent(WebTransportSession session, WebTransportDatagram datagram);

    /**
     * 数据报发送失败时调用。
     *
     * @param session 发送数据报的会话
     * @param datagram 发送失败的数据报
     * @param cause 失败原因
     */
    void onDatagramSendFailed(WebTransportSession session, WebTransportDatagram datagram, Throwable cause);

    /**
     * 默认的 Noop 实现。
     */
    WebTransportDatagramObserver NOOP = new WebTransportDatagramObserver() {
        @Override
        public void onDatagramReceived(WebTransportSession session, WebTransportDatagram datagram) {
            // No-op
        }

        @Override
        public void onDatagramSent(WebTransportSession session, WebTransportDatagram datagram) {
            // No-op
        }

        @Override
        public void onDatagramSendFailed(WebTransportSession session, WebTransportDatagram datagram, Throwable cause) {
            // No-op
        }
    };
}
