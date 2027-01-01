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
package com.itxinfei.insurance.framework.rule.runtime.builtinaction;

import com.itxinfei.insurance.framework.rule.action.ActionId;
import com.itxinfei.insurance.framework.rule.model.library.action.annotation.ActionBean;
import com.itxinfei.insurance.framework.rule.model.library.action.annotation.ActionMethod;
import com.itxinfei.insurance.framework.rule.model.library.action.annotation.ActionMethodParameter;

/**
 * @since 2016年9月30日
 */
@ActionBean(name="循环操作")
public class LoopAction {
	public static final String BREAK_LOOP_ACTION_ID="_loop_break__";
	@ActionMethod(name="中断循环")
	@ActionMethodParameter(names={})
	@ActionId(BREAK_LOOP_ACTION_ID)
	public String breakLoop(){
		return "break";
	}
}
