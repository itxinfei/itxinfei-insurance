/*******************************************************************************
 * Copyright (c) 2026 itxinfei（心飞为你飞）
 * Copyright (c) 2026 itxinfei（心飞为你飞）
 * 
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License.  You may obtain a copy
 * of the License at
 * 
 *   http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.  See the
 * License for the specific language governing permissions and limitations under
 * the License.
 ******************************************************************************/
package com.itxinfei.insurance.rule.console.servlet.console;

/**
 * @since 2017年11月28日
 */
public class DebugMessage {
	private String message;
	private long timestamp;
	public DebugMessage(String message) {
		this.message=message;
		this.timestamp=System.currentTimeMillis();
	}
	public String getMessage() {
		return message;
	}
	public long getTimestamp() {
		return timestamp;
	}
}
