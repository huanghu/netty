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
import io.netty.buffer.Unpooled;

/**
 * {@link WebTransportDatagram} 的默认实现。
 */
public final class DefaultWebTransportDatagram implements WebTransportDatagram {

    private final ByteBuf data;
    private final boolean reliable;
    private final boolean ordered;

    /**
     * 创建一个新的 {@link DefaultWebTransportDatagram} 实例。
     *
     * @param data 数据报内容
     * @param reliable 是否可靠
     * @param ordered 是否有序
     */
    public DefaultWebTransportDatagram(ByteBuf data, boolean reliable, boolean ordered) {
        this.data = data != null ? data : Unpooled.EMPTY_BUFFER;
        this.reliable = reliable;
        this.ordered = ordered;
    }

    /**
     * 创建一个新的 {@link DefaultWebTransportDatagram} 实例，默认是可靠和有序的。
     *
     * @param data 数据报内容
     */
    public DefaultWebTransportDatagram(ByteBuf data) {
        this(data, true, true);
    }

    @Override
    public ByteBuf data() {
        return data;
    }

    @Override
    public boolean isReliable() {
        return reliable;
    }

    @Override
    public boolean isOrdered() {
        return ordered;
    }
}
