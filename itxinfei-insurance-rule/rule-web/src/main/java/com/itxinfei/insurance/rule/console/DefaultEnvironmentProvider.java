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
package com.itxinfei.insurance.rule.console;

import java.util.ArrayList;
import java.util.List;

import com.itxinfei.insurance.rule.console.servlet.RequestContext;

/**
 * @since 2016年5月25日
 */
public class DefaultEnvironmentProvider implements EnvironmentProvider {

	@Override
	public User getLoginUser(RequestContext context) {
		DefaultUser user=new DefaultUser();
		user.setCompanyId("itxinfei");
		user.setUsername("admin");
		user.setAdmin(true);
		return user;
	}

	@Override
	public List<User> getUsers() {
		DefaultUser user1=new DefaultUser();
		user1.setCompanyId("itxinfei");
		user1.setUsername("user1");
		DefaultUser user2=new DefaultUser();
		user2.setCompanyId("itxinfei");
		user2.setUsername("user2");
		DefaultUser user3=new DefaultUser();
		user3.setCompanyId("itxinfei");
		user3.setUsername("user3");
		List<User> users=new ArrayList<User>();
		users.add(user1);
		users.add(user2);
		users.add(user3);
		return users;
	}
}
