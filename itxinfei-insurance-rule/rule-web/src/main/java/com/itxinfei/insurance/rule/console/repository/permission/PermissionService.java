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
package com.itxinfei.insurance.rule.console.repository.permission;
/**
 * @since 2016年9月1日
 */
public interface PermissionService {
	boolean isAdmin();
	
	boolean projectHasPermission(String path);
	
	boolean projectPackageHasReadPermission(String path);
	boolean projectPackageHasWritePermission(String path);
	
	boolean fileHasWritePermission(String path);
	boolean fileHasReadPermission(String path);
}
