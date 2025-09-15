/*
 * Copyright (c) 2020 pig4cloud Authors. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */

package com.yiya.code.constant;

/**
 * 缓存的key 常量
 *
 * @author zhangxb
 * @date 2022/11/13
 */
public interface CacheConstants {

    /**
     * oauth 请求凭证
     */
    String PROJECT_OAUTH_ACCESS = "token:access_token";
    /**
     * oauth 刷新凭证
     */
    String PROJECT_OAUTH_REFRESH_ACCESS = "token:refresh_token";
    /**
     * oauth 用户登录记录
     */
    String PROJECT_OAUTH_USER = "token:user:";
    /**
     * 用户信息
     */
    String PROJECT_OAUTH_USERINFO = "token:userinfo:";

}
