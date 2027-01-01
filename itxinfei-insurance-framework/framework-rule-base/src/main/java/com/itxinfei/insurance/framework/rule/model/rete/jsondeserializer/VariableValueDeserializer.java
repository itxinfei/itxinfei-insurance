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
package com.itxinfei.insurance.framework.rule.model.rete.jsondeserializer;

import com.itxinfei.insurance.framework.rule.model.library.Datatype;
import com.itxinfei.insurance.framework.rule.model.rete.JsonUtils;
import com.itxinfei.insurance.framework.rule.model.rule.Value;
import com.itxinfei.insurance.framework.rule.model.rule.ValueType;
import com.itxinfei.insurance.framework.rule.model.rule.VariableValue;
import org.codehaus.jackson.JsonNode;

/**
 * @since 2015年3月6日
 */
public class VariableValueDeserializer implements ValueDeserializer {
	@Override
	public Value deserialize(JsonNode jsonNode) {
		VariableValue value=new VariableValue();
		value.setArithmetic(JsonUtils.parseComplexArithmetic(jsonNode));
		String datatypeText=JsonUtils.getJsonValue(jsonNode, "datatype");
		if(datatypeText!=null){
			value.setDatatype(Datatype.valueOf(datatypeText));
		}
		value.setVariableCategory(JsonUtils.getJsonValue(jsonNode, "variableCategory"));
		value.setVariableLabel(JsonUtils.getJsonValue(jsonNode, "variableLabel"));
		value.setVariableName(JsonUtils.getJsonValue(jsonNode, "variableName"));
		return value;
	}

	@Override
	public boolean support(ValueType type) {
		return type.equals(ValueType.Variable);
	}
}
