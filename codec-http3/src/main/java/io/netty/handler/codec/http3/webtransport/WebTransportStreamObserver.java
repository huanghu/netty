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
 * WebTransport 流观测器接口，用于观测流的生命周期和关键事件。
 */
public interface WebTransportStreamObserver {

    /**
     * 流已建立时调用。
     *
     * @param stream 已建立的流
     */
    void onStreamEstablished(WebTransportStream stream);

    /**
     * 流即将关闭时调用。
     *
     * @param stream 即将关闭的流
     */
    void onStreamClosing(WebTransportStream stream);

    /**
     * 流已关闭时调用。
     *
     * @param stream 已关闭的流
     */
    void onStreamClosed(WebTransportStream stream);

    /**
     * 流发生错误时调用。
     *
     * @param stream 发生错误的流
     * @param cause 错误原因
     */
    void onStreamError(WebTransportStream stream, Throwable cause);

    /**
     * 流接收到数据时调用。
     *
     * @param stream 接收数据的流
     * @param data 接收到的数据
     */
    void onStreamDataReceived(WebTransportStream stream, ByteBuf data);

    /**
     * 流发送数据时调用。
     *
     * @param stream 发送数据的流
     * @param data 发送的数据
     */
    void onStreamDataSent(WebTransportStream stream, ByteBuf data);

    /**
     * 默认的 Noop 实现。
     */
    WebTransportStreamObserver NOOP = new WebTransportStreamObserver() {
        @Override
        public void onStreamEstablished(WebTransportStream stream) {
            // No-op
        }

        @Override
        public void onStreamClosing(WebTransportStream stream) {
            // No-op
        }

        @Override
        public void onStreamClosed(WebTransportStream stream) {
            // No-op
        }

        @Override
        public void onStreamError(WebTransportStream stream, Throwable cause) {
            // No-op
        }

        @Override
        public void onStreamDataReceived(WebTransportStream stream, ByteBuf data) {
            // No-op
        }

        @Override
        public void onStreamDataSent(WebTransportStream stream, ByteBuf data) {
            // No-op
        }
    };
}
