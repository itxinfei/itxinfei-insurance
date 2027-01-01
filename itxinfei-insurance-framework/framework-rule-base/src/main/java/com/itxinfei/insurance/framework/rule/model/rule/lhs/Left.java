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
package com.itxinfei.insurance.framework.rule.model.rule.lhs;

import com.itxinfei.insurance.framework.rule.model.rule.SimpleArithmetic;

/**
 * @since 2014年12月29日
 */
public class Left {
	private LeftPart leftPart;
	private LeftType type;
	private SimpleArithmetic arithmetic;
	public LeftPart getLeftPart() {
		return leftPart;
	}
	public void setLeftPart(LeftPart leftPart) {
		this.leftPart = leftPart;
	}
	public SimpleArithmetic getArithmetic() {
		return arithmetic;
	}
	public void setArithmetic(SimpleArithmetic arithmetic) {
		this.arithmetic = arithmetic;
	}
	public LeftType getType() {
		return type;
	}
	public void setType(LeftType type) {
		this.type = type;
	}
}
