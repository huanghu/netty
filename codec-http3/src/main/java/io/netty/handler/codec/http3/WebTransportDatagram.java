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

import io.netty.buffer.ByteBuf;

/**
 * WebTransport 数据报接口，代表一个 WebTransport 数据报。
 */
public interface WebTransportDatagram {

    /**
     * 获取数据报内容。
     *
     * @return 数据报内容
     */
    ByteBuf data();

    /**
     * 检查数据报是否是可靠的。
     *
     * @return 如果数据报是可靠的，则返回 true，否则返回 false
     */
    boolean isReliable();

    /**
     * 检查数据报是否是有序的。
     *
     * @return 如果数据报是有序的，则返回 true，否则返回 false
     */
    boolean isOrdered();
}
