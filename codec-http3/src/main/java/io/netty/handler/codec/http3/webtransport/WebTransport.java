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
 * Entry point for WebTransport over HTTP/3.
 * Provides factory methods for creating server and client configurations.
 */
public final class WebTransport {

    private WebTransport() {
        // No instance
    }

    /**
     * Creates a new WebTransport codec instance.
     *
     * @return a new WebTransport codec
     */
    public static WebTransportCodec newCodec() {
        return new WebTransportCodec();
    }

    /**
     * Creates a new WebTransport codec instance with custom observability context.
     *
     * @param observabilityContext the observability context to use
     * @return a new WebTransport codec
     */
    public static WebTransportCodec newCodec(WebTransportObservabilityContext observabilityContext) {
        return new WebTransportCodec(observabilityContext);
    }
}
