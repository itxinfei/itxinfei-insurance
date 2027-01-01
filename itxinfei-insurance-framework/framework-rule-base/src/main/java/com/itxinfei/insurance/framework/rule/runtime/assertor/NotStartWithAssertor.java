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
package com.itxinfei.insurance.framework.rule.runtime.assertor;

import com.itxinfei.insurance.framework.rule.model.library.Datatype;
import com.itxinfei.insurance.framework.rule.model.rule.Op;

/**
 * @since 2015年1月6日
 */
public class NotStartWithAssertor implements Assertor {

	public boolean eval(Object left, Object right,Datatype datatype) {
		if(left==null || right==null){
			return false;
		}
		if(!(left instanceof String) || !(right instanceof String)){
			return false;
		}
		String leftStr=(String)left;
		String rightStr=(String)right;
		if(!leftStr.startsWith(rightStr)){
			return true;
		}
		return false;
	}

	public boolean support(Op op) {
		return op.equals(Op.NotStartWith);
	}
}
