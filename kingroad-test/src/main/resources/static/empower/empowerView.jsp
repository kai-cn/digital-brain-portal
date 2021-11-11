<html>
<head>
    <#include "/include/head.ftl" />
    <link rel="stylesheet" type="text/css" href='${request.contextPath}/${themePath}/admin/css/main.css'/>
    <script type="text/javascript" src='${request.contextPath}/empower/empowerView.js'></script>
</head>
<body>
<div class="easyui-layout yContent" fit="true">
    <div class="pTable">
        <table class="lookTable">
                                                                                                <tr class="lbg">
                        <th> 名称:</th>
                        <td class="lt"><span id="name"></span></td>
                                                                                                                                                    <th> 描述:</th>
                        <td class="lt"><span id="descrption"></span></td>
                    </tr>
                                                                                                        <tr class="lbg">
                        <th> 创建时间:</th>
                        <td class="lt"><span id="createTime"></span></td>
                                                                                                                                                    <th> 创建人:</th>
                        <td class="lt"><span id="createUser"></span></td>
                    </tr>
                                                        </table>
            <div class="pButton">
                <input name="id" type="hidden" id="id"/>
                <a href="#" id="btnClose" class="pCancel">关闭</a>
            </div>
    </div>
</div>
</body>
</html>