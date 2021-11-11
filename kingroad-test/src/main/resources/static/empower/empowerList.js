var EmpowerList = function () {
    // jsp页面中的表格和工具栏
    var tableId = "empowerList";
    var tableTitle = "empowerListTb";
    // js对应的后台主类
    var mainService = "empower";
    var delMethod = "delEmpowerById";
    var listMethod = "pageDataList";
    // 添加、修改页面路径
    var addPage = root + "/empower/empowerInput";
    var viewPage = root + "/empower/empowerView";
    var updatePage = addPage;
    // 添加、查询、重置按钮
    var rowUpdate = ".rowUpdate";
    var rowDel = ".rowDel";
    var rowView = ".rowView";
    return {
        // 初始化函数
        init: function () {
            this.initGrid();
            this.initCondition();
            this.initEvent();
            this.initPager();
            this.search();
        },
        // 初始化表格
        initGrid: function () {
            $('#' + tableId).datagrid(this.buildGrid());
        },
        // 初始化查询条件
        initCondition: function () {
            //初始化App状态(state)的字典下拉控件
            /*$("#state").combobox({
                required: true,
                data: window.allstates,
                valueField: 'id',
                textField: 'name',
                panelHeight: 'auto',
                editable: false,
                prompt: 'App状态'
            });
            $('#createTime').datebox({
                required: true,
                prompt: '创建时间'
            });*/
        },

        //初始化页面中事件
        initEvent: function () {
            var m = this;
            $("#btn_search").click(function () {
                m.search(1, 20);
            });
            $("#btn_reset").click(function () {
                m.reset();
            });
            $("#btn_add").click(function () {
                m.add();
            });
            // 行编辑按钮
            $("body").on("click", rowUpdate, function () {
                var row = $($(this).parents(".datagrid-row")[0]);
                var id = row.find("td[field=id] div").text();
                m.update(id);
            });
            // 行删除按钮
            $("body").on("click", rowDel, function () {
                var row = $($(this).parents(".datagrid-row")[0]);
                var id = row.find("td[field=id] div").text();
                m.del(id);
            });
            // 查看按钮
            $("body").on("click", rowView, function () {
                var row = $($(this).parents(".datagrid-row")[0]);
                var id = row.find("td[field=id] div").text();
                m.view(id);
            });
        },

        // 删除记录方法
        del: function (id) {
            var m = this;
            CommonPage.del(m, id, mainService, delMethod);
        },
        // 修改方法
        update: function (id) {
            var href = updatePage + "?id=" + id;
            this.openTab(href, '修改', 2, {w: 650, h: 350});
        },
        // 查看方法
        view: function (id) {
            var href = viewPage + "?id=" + id;
            this.openTab(href, '查看', 2, {w: 650, h: 350});
        },
        // 添加
        add: function () {
            var href = addPage;
            this.openTab(href, '新增', 2, {w: 650, h: 350});
        },

        // 初始化分页
        initPager: function () {
            var m = this;
            CommonPage.initPager(m, tableId);
        },

        buildParams: function () {
            var ret = CommonPage.buildParams(this, tableId, tableTitle);
            ret.name = $("#name").val();
            //ret.state = $("#state").combobox("getValue");
            //ret.createTime = $("#createTime").datetimebox("getValue");
            removeSpaceProps(ret);
            return ret;
        },
        setPageParams: function (pageNumber) {
            $('#' + tableId).datagrid('getPager').pagination('refresh', { // 改变选项并刷新分页栏信息
                pageNumber: pageNumber
            });
        },
        // 查询事件
        search: function (pageNumber, pageSize) {
            CommonPage.search(this, tableId, pageNumber, pageSize, mainService, listMethod);
        },
        // 重置页面数据
        reset: function () {
            // 将工具栏中的数据清空
            $("#name").val("");
            //$("#state").combobox('setValue', '');
            //$("#createTime").datetimebox("setValue",'');
            window.EmpowerObj.init();
        },
        openTab: function (url, title, type, config) {
            CommonPage.openTab(this, url, title, type, config);
        },
        //采用easyui进行弹出页面的处理
        openWin: function (url, title, config) {
            CommonPage.openWinEx(url, title, config);
        },
        //采用easyui进行关闭页面
        closeWin: function () {
            var m = this;
            $('#win').window('close');
        },
        //构建列表的数据列及Grid
        buildGrid: function () {
            var columns = [
                                    {
                        field: 'id',
                        title: '编码',
                        width: 100,
                        sortable: true,
                        align: 'center'
                                                    , hidden: true
                                            },
                                    {
                        field: 'name',
                        title: '名称',
                        width: 100,
                        sortable: true,
                        align: 'center'
                                            },
                                    {
                        field: 'descrption',
                        title: '描述',
                        width: 100,
                        sortable: true,
                        align: 'center'
                                            },
                                    {
                        field: 'createTime',
                        title: '创建时间',
                        width: 100,
                        sortable: true,
                        align: 'center'
                                            },
                                    {
                        field: 'createUser',
                        title: '创建人',
                        width: 100,
                        sortable: true,
                        align: 'center'
                                            },
                                {
                    title: '操作',
                    field: 'opt',
                    width: 80,
                    align: 'center',
                    formatter: function (value, rec) {
                        var str = '';
                        str += '&nbsp;<img src="' + iconPreUrl + 'bainji.png" border="0" class="rowUpdate" />';
                        str += '&nbsp;&nbsp;<img src="' + iconPreUrl + 'cancel.png"  border="0"  class="rowDel"/>';
                        str += '&nbsp;&nbsp;<img src="' + iconPreUrl + 'chakan.png" border="0"  class="rowView"/>';
                        return str;
                    }
                }];

            return {
                idField: 'id',
                fit: true,
                loadMsg: '数据加载中...',
                pageSize: 20, // 一页显示20条数据
                pagination: true,
                nowrap: false,
                sortOrder: 'asc',
                rownumbers: true,
                singleSelect: true,
                fitColumns: true,
                showFooter: true,
                view: emptyView, // 来自common.js
                emptyMsg: '不存在符合条件的数据！',
                frozenColumns: [[]],
                columns: [columns]
            };
        }
    }
}

$(function () {
    window.EmpowerObj = EmpowerList();
    window.EmpowerObj.init();
})