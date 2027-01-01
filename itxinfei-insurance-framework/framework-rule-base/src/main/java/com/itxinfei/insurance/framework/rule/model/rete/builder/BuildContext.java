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
package com.itxinfei.insurance.framework.rule.model.rete.builder;

import com.itxinfei.insurance.framework.rule.model.library.ResourceLibrary;
import com.itxinfei.insurance.framework.rule.model.rete.ObjectTypeNode;
import com.itxinfei.insurance.framework.rule.model.rule.Rule;
import com.itxinfei.insurance.framework.rule.model.rule.lhs.BaseCriteria;

/**
 * @since 2015年1月8日
 */
public interface BuildContext {
	String getObjectType(BaseCriteria criteria);
	ObjectTypeNode getObjectTypeNode(BaseCriteria criteria);
	boolean assertSameType(BaseCriteria left,BaseCriteria right);
	ResourceLibrary getResourceLibrary();
	ObjectTypeNode buildObjectTypeNode(String className);
	int nextId();
	void setCurrentRule(Rule rule);
	boolean currentRuleIsDebug();
}
