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

/**
 * 可观测性钩子，用于监控 WebTransport 会话、流和数据报的活动。
 */
public interface WebTransportObserver {

    /**
     * 当 WebTransport 会话创建时调用。
     *
     * @param sessionId 会话 ID
     */
    void onSessionCreated(String sessionId);

    /**
     * 当 WebTransport 会话关闭时调用。
     *
     * @param sessionId 会话 ID
     */
    void onSessionClosed(String sessionId);

    /**
     * 当 WebTransport 流创建时调用。
     *
     * @param sessionId 会话 ID
     * @param streamId 流 ID
     */
    void onStreamCreated(String sessionId, long streamId);

    /**
     * 当 WebTransport 流关闭时调用。
     *
     * @param sessionId 会话 ID
     * @param streamId 流 ID
     */
    void onStreamClosed(String sessionId, long streamId);

    /**
     * 当 WebTransport 流接收数据时调用。
     *
     * @param sessionId 会话 ID
     * @param streamId 流 ID
     * @param bytesRead 读取的字节数
     */
    void onStreamDataRead(String sessionId, long streamId, int bytesRead);

    /**
     * 当 WebTransport 流发送数据时调用。
     *
     * @param sessionId 会话 ID
     * @param streamId 流 ID
     * @param bytesWritten 写入的字节数
     */
    void onStreamDataWritten(String sessionId, long streamId, int bytesWritten);

    /**
     * 当 WebTransport 数据报接收时调用。
     *
     * @param sessionId 会话 ID
     * @param bytesRead 读取的字节数
     */
    void onDatagramRead(String sessionId, int bytesRead);

    /**
     * 当 WebTransport 数据报发送时调用。
     *
     * @param sessionId 会话 ID
     * @param bytesWritten 写入的字节数
     */
    void onDatagramWritten(String sessionId, int bytesWritten);

    /**
     * 当 WebTransport 操作发生错误时调用。
     *
     * @param sessionId 会话 ID
     * @param cause 错误原因
     */
    void onError(String sessionId, Throwable cause);
}
