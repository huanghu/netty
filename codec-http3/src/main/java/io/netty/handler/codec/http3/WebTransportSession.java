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
import io.netty.handler.codec.quic.QuicStreamChannel;
import io.netty.util.AttributeKey;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * WebTransport 会话接口，代表一个 WebTransport 连接。
 */
public interface WebTransportSession {

    /**
     * 用于在 Channel 上存储 WebTransport 会话的属性键。
     */
    AttributeKey<WebTransportSession> SESSION_KEY = AttributeKey.valueOf("webtransport.session");

    /**
     * 获取会话 ID。
     *
     * @return 会话 ID
     */
    String sessionId();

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
     * 创建一个新的双向流。
     *
     * @return 新创建的流
     */
    ChannelFuture createBidirectionalStream();

    /**
     * 创建一个新的单向流。
     *
     * @return 新创建的流
     */
    ChannelFuture createUnidirectionalStream();

    /**
     * 发送数据报。
     *
     * @param data 数据报内容
     * @return 发送操作的 Future
     */
    ChannelFuture sendDatagram(ByteBuf data);

    /**
     * 关闭会话。
     *
     * @return 关闭操作的 Future
     */
    ChannelFuture close();

    /**
     * 检查会话是否已关闭。
     *
     * @return 如果会话已关闭，则返回 true，否则返回 false
     */
    boolean isClosed();
}
