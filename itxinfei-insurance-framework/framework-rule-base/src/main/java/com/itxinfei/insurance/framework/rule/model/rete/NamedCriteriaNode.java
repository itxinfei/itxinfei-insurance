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
package com.itxinfei.insurance.framework.rule.model.rete;

import com.itxinfei.insurance.framework.rule.model.rule.lhs.NamedCriteria;
import com.itxinfei.insurance.framework.rule.runtime.rete.Activity;
import com.itxinfei.insurance.framework.rule.runtime.rete.CriteriaActivity;
import com.itxinfei.insurance.framework.rule.runtime.rete.NamedCriteriaActivity;

import java.util.Map;

/**
 * @since 2016年8月15日
 */
public class NamedCriteriaNode extends BaseReteNode implements ConditionNode{
	private String criteriaInfo;
	private NamedCriteria criteria;
	private NodeType nodeType=NodeType.namedCriteria;
	private boolean debug;
	public NamedCriteriaNode() {
		super(0);
	}
	public NamedCriteriaNode(NamedCriteria criteria,int id,boolean debug) {
		super(id);
		this.criteria = criteria;
		setCriteriaInfo(criteria.getId());
		this.debug=debug;
	}
	@Override
	public NodeType getNodeType() {
		return nodeType;
	}
	@Override
	public NamedCriteria getCriteria() {
		return criteria;
	}
	public void setCriteria(NamedCriteria criteria) {
		this.criteria = criteria;
	}
	@Override
	public String getCriteriaInfo() {
		return criteriaInfo;
	}
	public void setCriteriaInfo(String criteriaInfo) {
		this.criteriaInfo = criteriaInfo;
	}
	@Override
	public Activity newActivity(Map<Object,Object> context) {
		if(context.containsKey(this)){
			return (CriteriaActivity)context.get(this);
		}
		NamedCriteriaActivity activity=new NamedCriteriaActivity(criteria,debug);
		for(Line line:lines){
			activity.addPath(line.newPath(context));
		}
		context.put(this, activity);
		return activity;
	}
}
