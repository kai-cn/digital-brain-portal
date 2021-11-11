var EmpowerView = function () {
	// js对应的后台主类
	var mainService = "empower";
	var getByIdMethod = "getEmpowerById";
	var id = urlp("id");
	return {
		init: function () {
			this.initForm();
			this.initEvent();
		},

		initEvent: function () {
			$("#btnClose").click(function () {
				parent.EmpowerObj.closeWin();
			});
		},

		// 初始化编辑页面
		initForm: function () {
			var m = this;
			var url = getUrlEx(mainService, getByIdMethod, {"id": id});
			//alert(url);
			$.get(url, function (d1) {
				var d = d1.data;
				// 给各个控件赋值
				//$("#state").text(dictName(window.allstates, d.state) || "");
									$("#id").text(d.id|| "");
									$("#name").text(d.name|| "");
									$("#descrption").text(d.descrption|| "");
									$("#createTime").text(d.createTime|| "");
									$("#createUser").text(d.createUser|| "");
							});

		}
	}
}

// 页面加载完成之后，执行初始化事件
$(function () {
	window.EmpowerViewObj = EmpowerView();
	window.EmpowerViewObj.init();
});