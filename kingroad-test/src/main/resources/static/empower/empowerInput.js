var EmpowerAdd = function () {
    var id = urlp("id");
    //传入的页面类型，一般有值为特殊类型，需要处理，如把数据返回到上一页面中
    var _type = urlp("_type");
    var mainService = "empower";
    var saveMethod = "saveOrUpdateEmpower";
    var getMethod = "getEmpowerById";
    return {
        init: function () {
            this.initComponent();
            this.loadData();
            this.initEvent();
            this.initValidator();
        },

        // 初始化EasyUI控件
        initComponent: function () {
            var m = this;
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
        //update时把数据加载到编辑框中，初始化加载数据
        loadData: function () {
            var m = this;
            var afFn = function (d) {
                //if (!!d.state)
                //    $("#state").combobox("setValue", d.state);
                //$("#tagId").datebox("setValue", d.createTime);
                                    $("#id").val(d.id);
                                    $("#name").val(d.name);
                                    $("#descrption").val(d.descrption);
                                    $("#createTime").val(d.createTime);
                                    $("#createUser").val(d.createUser);
                                $("#form").form('validate');
                if (!!id) {
                    //$('#id').attr('readonly', true);  //设置输入框为禁用
                    //  $("#upchain").combobox({disabled: true});  //设置下拉款为禁用
                }
            }
            CommonPage.loadData(this, id, mainService, getMethod, afFn);
        },

        // 初始化事件
        initEvent: function () {
            var m = this;
            $("#btnSave").click(function () {
                m.submit();
            });
            $("#btnClose").click(function () {
                m.reset();
            });
        },

        // 提交事件，新加或修改接入应用时执行
        submit: function () {
            var m = this;
            var bfFn = function (obj) {
                // todo:手动修改通过obj取到的值
                //带有请选择，其值最好去掉
                // var src = $("#src").combobox("getValue");
                //if (!src || src == -1) {
                //  obj.src = undefined;
                // } else {
                //    obj.src.id = src;
                // }
            }
            var afFn = function () {
                parent.EmpowerObj.search();
                parent.EmpowerObj.closeWin();
            }
            CommonPage.submit(this, "form", mainService, saveMethod, bfFn, afFn, _type, id);
        },

        // 取消按钮，关闭弹出窗
        reset: function () {
            var m = this;
                            $("#id").val('');
                            $("#name").val('');
                            $("#descrption").val('');
                            $("#createTime").val('');
                            $("#createUser").val('');
                        parent.EmpowerObj.closeWin();
        },

        // 提交时，验证数据
        verificationFormData: function (obj) {
            return "";
        },

        initValidator: function () {
            $("#id").validatebox({
                required: true
            });
        },

        openTab: function (url, title, type, config) {
            CommonPage.openTab(this, url, title, type, config);
        },

        //采用easyui进行弹出页面的处理
        openWin: function (url, title) {
            CommonPage.openWin(url, title, "win", "winFrame", 650, 450);
        },

        //采用easyui进行关闭页面
        closeWin: function () {
            var m = this;
            $('#win').window('close');
        }
    }
}

// 页面加载完成之后，执行初始化事件
$(function () {
    window.EmpowerAddObj = EmpowerAdd();
    window.EmpowerAddObj.init();
})