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
 * {@link WebTransportObserver} 的空实现，所有方法都不执行任何操作。
 */
public final class NoopWebTransportObserver implements WebTransportObserver {

    /**
     * {@link NoopWebTransportObserver} 的单例实例。
     */
    public static final NoopWebTransportObserver INSTANCE = new NoopWebTransportObserver();

    private NoopWebTransportObserver() {
        // 私有构造函数，防止外部实例化
    }

    @Override
    public void onSessionCreated(String sessionId) {
        // 空实现
    }

    @Override
    public void onSessionClosed(String sessionId) {
        // 空实现
    }

    @Override
    public void onStreamCreated(String sessionId, long streamId) {
        // 空实现
    }

    @Override
    public void onStreamClosed(String sessionId, long streamId) {
        // 空实现
    }

    @Override
    public void onStreamDataRead(String sessionId, long streamId, int bytesRead) {
        // 空实现
    }

    @Override
    public void onStreamDataWritten(String sessionId, long streamId, int bytesWritten) {
        // 空实现
    }

    @Override
    public void onDatagramRead(String sessionId, int bytesRead) {
        // 空实现
    }

    @Override
    public void onDatagramWritten(String sessionId, int bytesWritten) {
        // 空实现
    }

    @Override
    public void onError(String sessionId, Throwable cause) {
        // 空实现
    }
}
