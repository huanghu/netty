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
import io.netty.buffer.Unpooled;

/**
 * WebTransportDatagram 接口的默认实现。
 */
public class DefaultWebTransportDatagram implements WebTransportDatagram {

    private final ByteBuf payload;
    private final long sourceStreamId;
    private final boolean reliable;

    /**
     * 创建一个新的 DefaultWebTransportDatagram 实例。
     *
     * @param payload 数据报的有效载荷
     * @param sourceStreamId 来源流 ID
     * @param reliable 是否可靠
     */
    public DefaultWebTransportDatagram(ByteBuf payload, long sourceStreamId, boolean reliable) {
        this.payload = payload != null ? payload : Unpooled.EMPTY_BUFFER;
        this.sourceStreamId = sourceStreamId;
        this.reliable = reliable;
    }

    @Override
    public ByteBuf payload() {
        return payload;
    }

    @Override
    public long sourceStreamId() {
        return sourceStreamId;
    }

    @Override
    public boolean isReliable() {
        return reliable;
    }

    /**
     * 释放数据报的资源。
     */
    public void release() {
        payload.release();
    }
}
