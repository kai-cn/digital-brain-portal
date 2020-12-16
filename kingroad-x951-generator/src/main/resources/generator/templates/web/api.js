/** LOAD_API_URL = ${url} **/
/**
 * ${tag} API
 * @Author waltfe <510857289@qq.com>
 * @CreateDate ${date?string('yyyy-MM-dd hh:mm:ss')}
 * @Desc X951代码生成器-WebApi模板kingraod
 */
import * as request from "@/utils/request";

export default {
<#list data as apiData>

	/**
	 * ${apiData.summary}
	 <#list apiData.parameters as parameter>
	 * @param {${parameter.type}} ${parameter.name} ${parameter.desc}
	</#list>
	 */
	${apiData.name}(params) {
		return request({
			url: `${apiData.host}`,
			method: '${apiData.method}',
			${apiData.paramType}: params
		})
	},
</#list>

}
