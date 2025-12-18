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
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;

/**
 * WebTransport 流接口，代表一个 WebTransport 流。
 */
public interface WebTransportStream {

    /**
     * 获取会话 ID。
     *
     * @return 会话 ID
     */
    String sessionId();

    /**
     * 获取流 ID。
     *
     * @return 流 ID
     */
    long streamId();

    /**
     * 获取底层 Channel。
     *
     * @return 底层 Channel
     */
    Channel channel();

    /**
     * 获取可观测性钩子。
     *
     * @return 可观测性钩子
     */
    WebTransportObserver observer();

    /**
     * 写入数据到流。
     *
     * @param data 要写入的数据
     * @return 写入操作的 Future
     */
    ChannelFuture write(ByteBuf data);

    /**
     * 写入数据到流并刷新。
     *
     * @param data 要写入的数据
     * @return 写入操作的 Future
     */
    ChannelFuture writeAndFlush(ByteBuf data);

    /**
     * 关闭流。
     *
     * @return 关闭操作的 Future
     */
    ChannelFuture close();

    /**
     * 检查流是否已关闭。
     *
     * @return 如果流已关闭，则返回 true，否则返回 false
     */
    boolean isClosed();
}
