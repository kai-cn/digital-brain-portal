<html>
<head>
    <#include "/include/head.ftl" />
    <link rel="stylesheet" type="text/css" href='${request.contextPath}/${themePath}/admin/css/main.css'/>
    <script src='${request.contextPath}/empower/empowerInput.js' charset="utf-8"></script>

</head>
<body>
<div class="easyui-layout yContent" fit="true">
    <form id="form" name="form" method="post">
        <input name="id" type="hidden" id="id"/>
        <div class="pTable">
            <table class="editTable">
                                                                                                                        <tr>
                            <th> 名称:</th>
                            <td class="et"><input name="name" id="name" class="bz_box"/></td>
                                                                                                                                                                                                                                            <th> 描述:</th>
                            <td class="et"><input name="descrption" id="descrption" class="bz_box"/></td>
                        </tr>
                                                                                                                                <tr>
                            <th> 创建时间:</th>
                            <td class="et"><input name="createTime" id="createTime" class="bz_box"/></td>
                                                                                                                                                                                                                                            <tr>
                                                        <th> 创建人:</th>
                            <td class="et"><input name="createUser" id="createUser" class="bz_box"/></td>
                        </tr>
                                                                        </table>
        </div>
        <div class="pButton">
            <a href="#" id="btnSave" class="pSubmit">提交</a>
            <a href="#" id="btnClose" class="pCancel">取消</a>
        </div>
        <div id="win" style="display:none;">
            <iframe scrolling="auto" id='winFrame' frameborder="0" src="" style="width:100%;height:100%; "></iframe>
        </div>
    </form>
</div>
</body>
</html>