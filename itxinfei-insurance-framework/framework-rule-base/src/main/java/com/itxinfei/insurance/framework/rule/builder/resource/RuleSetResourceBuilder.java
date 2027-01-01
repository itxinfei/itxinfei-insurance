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
package com.itxinfei.insurance.framework.rule.builder.resource;

import com.itxinfei.insurance.framework.rule.model.rule.RuleSet;
import com.itxinfei.insurance.framework.rule.parse.deserializer.RuleSetDeserializer;
import org.dom4j.Element;

/**
 * @since 2014年12月22日
 */
public class RuleSetResourceBuilder implements ResourceBuilder<RuleSet> {
	private RuleSetDeserializer ruleSetDeserializer;
	public RuleSet build(Element root) {
		return ruleSetDeserializer.deserialize(root);
	}
	public boolean support(Element root) {
		return ruleSetDeserializer.support(root);
	}
	public ResourceType getType() {
		return ResourceType.RuleSet;
	}
	public void setRuleSetDeserializer(RuleSetDeserializer ruleSetDeserializer) {
		this.ruleSetDeserializer = ruleSetDeserializer;
	}
}
