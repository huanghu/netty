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

/**
 * WebTransport 可观测性上下文接口，提供会话、流和数据报的观测钩子。
 */
public interface WebTransportObservabilityContext {

    /**
     * 获取会话观测器。
     *
     * @return 会话观测器
     */
    WebTransportSessionObserver sessionObserver();

    /**
     * 获取流观测器。
     *
     * @return 流观测器
     */
    WebTransportStreamObserver streamObserver();

    /**
     * 获取数据报观测器。
     *
     * @return 数据报观测器
     */
    WebTransportDatagramObserver datagramObserver();

    /**
     * 默认的 Noop 实现。
     */
    WebTransportObservabilityContext NOOP = new WebTransportObservabilityContext() {
        @Override
        public WebTransportSessionObserver sessionObserver() {
            return WebTransportSessionObserver.NOOP;
        }

        @Override
        public WebTransportStreamObserver streamObserver() {
            return WebTransportStreamObserver.NOOP;
        }

        @Override
        public WebTransportDatagramObserver datagramObserver() {
            return WebTransportDatagramObserver.NOOP;
        }
    };
}
