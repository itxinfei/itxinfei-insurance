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
package com.itxinfei.insurance.framework.rule.model.function.impl;

import com.itxinfei.insurance.framework.rule.RuleException;
import com.itxinfei.insurance.framework.rule.Utils;
import com.itxinfei.insurance.framework.rule.model.function.Argument;
import com.itxinfei.insurance.framework.rule.model.function.FunctionDescriptor;
import com.itxinfei.insurance.framework.rule.runtime.WorkingMemory;

/**
 * @since 2015年7月30日
 */
public class StringLengthFunctionDescriptor implements FunctionDescriptor {
	private boolean disabled=false;
	@Override
	public Argument getArgument() {
		Argument arg=new Argument();
		arg.setName("对象");
		arg.setNeedProperty(true);
		return arg;
	}

	@Override
	public Object doFunction(Object object, String property,WorkingMemory workingMemory) {
		Object obj=Utils.getObjectProperty(object, property);
		if(obj==null){
			return 0;
		}else if(!(obj instanceof String)){
			throw new RuleException("Function[StringLength] parameter value must be String.");
		}
		return obj.toString().length();
	}

	@Override
	public String getName() {
		return "StringLength";
	}

	@Override
	public String getLabel() {
		return "计算字符长度";
	}

	@Override
	public boolean isDisabled() {
		return disabled;
	}
	public void setDisabled(boolean disabled) {
		this.disabled = disabled;
	}
}
