<html>
<head>
	<#include "/include/head.ftl" />
	<link rel="stylesheet" type="text/css" href='${request.contextPath}/${themePath}/admin/css/main.css'/>
	<script src='${request.contextPath}/empower/empowerList.js' charset="utf-8"></script>
</head>
<body>
<div class="easyui-layout yTable br20" fit="true">
	<div id="empowerListTb" class="datagrid-toolbar clearfix">
		<div class="sPart">
			<input type="text" name="name" id="name" class="w100" placeholder="名称"/>
		</div>
		<#--
		<div class="sPart">
			<select type="text" name="state" id="state" class="w100" placeholder="状态"></select>
		</div>
		<div class="sPart">
			<input type="text" name="createTime" id="createTime" class="w100" placeholder="创建时间"/>
		</div>
		-->
		<div class="sPart">
			<a href="#" id="btn_search" class="bQuery dButton">查询</a>
		</div>
		<div class="sPart">
			<a href="#" id="btn_reset" class="bReset dButton">重置</a>
		</div>
		<div class="sPart">
			<a href="#" id="btn_add" class="bAdd dButton">添加</a>
		</div>
	</div>
	<table id="empowerList" class="easyui-datagrid" data-options="toolbar:'#empowerListTb'">
	</table>
	<div id="win" style="display:none;">
		<iframe scrolling="auto" id='winFrame' frameborder="0" src="" style="width:100%;height:100%; ">
		</iframe>
	</div>
</div>
</body>
</html>