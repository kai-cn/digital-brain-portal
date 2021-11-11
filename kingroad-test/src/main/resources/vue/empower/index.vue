<template>
    <div class="app-container">
        <el-row>
            <el-col :span="24" :xs="24">
                <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="100px">
                    <el-form-item label="名称" prop="name">
                        <el-input v-model="queryParams.name" placeholder="请输入名称" clearable size="small"
                                  style="width: 240px"
                                  @keyup.enter.native="handleQuery"/>
                    </el-form-item>
                    <el-form-item>
                        <el-button type="cyan" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
                        <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAdd">新增
                        </el-button>
                    </el-form-item>
                </el-form>
                <vxe-grid ref="xTable" border resizable height="auto" :loading="loading"
                          :seq-config="{  startIndex: (tablePage.currentPage - 1) * tablePage.pageSize,  }"
                          :pager-config="tablePage" :columns="tableColumn" :data="tableData"
                          @page-change="handlePageChange">
                    <template v-slot:operate="{ row }">
                        <el-button type="success" icon="el-icon-edit" circle @click="handleUpdate(row)"/>
                        <el-button type="danger" icon="el-icon-delete" circle @click="handleDelete(row)"/>
                    </template>
                </vxe-grid>
            </el-col>
        </el-row>
        <!--新增或编辑的弹框-->
        <el-dialog :title="title" :visible.sync="dialogOpen" width="60%">
            <EmpowerInput v-if="dialogOpen" @cancel="cancel" :id="currentId"/>
        </el-dialog>
    </div>
</template>

<script>

    import {delById, getPageData} from '@/api/meterage/empower'
    import EmpowerInput from '@/views/meterage/empower/input'

    export default {
        name: 'Empower',
        components: {EmpowerInput},
        data() {
            return {
                // 遮罩层
                loading: false,
                // 弹出层标题
                title: '新增',
                // 弹出层状态
                dialogOpen: false,
                currentId: undefined,
                tablePage: {
                    total: 0,
                    currentPage: 1,
                    pageSize: 15,
                    align: 'left',
                    pageSizes: [15, 30, 50, 100, 200, 500],
                    layouts: ['Sizes', 'PrevJump', 'PrevPage', 'Number', 'NextPage', 'NextJump', 'FullJump', 'Total'],
                    perfect: true
                },
                tableColumn: [
                    {type: 'seq', title: ' ', width: 50, align: 'center'},
                                        {field: 'id',title: '编码',width: 100, align: 'center', visible: false},
                                        {field: 'name',title: '名称',width: 100, align: 'center'},
                                        {field: 'descrption',title: '描述',width: 100, align: 'center'},
                                        {field: 'createTime',title: '创建时间',width: 100, align: 'center'},
                                        {field: 'createUser',title: '创建人',width: 100, align: 'center'},
                                        {title: '操作', width: 120, align: 'center', slots: {default: 'operate'}}
                ],
                tableData: [],
                // 查询参数
                queryParams: {
                    pageNumber: 1,
                    pageSize: 15,
                    name: undefined
                }
            }
        },
        watch: {},
        created() {
            this.searchPage()
        },
        methods: {
            handlePageChange({currentPage, pageSize}) {
                this.tablePage.currentPage = currentPage
                this.tablePage.pageSize = pageSize
                this.queryParams.pageSize = pageSize
                this.queryParams.pageNumber = currentPage
                this.searchPage()
            },
            /** 查询列表 */
            searchPage() {
                getPageData(this.queryParams).then((res) => {
                    this.tableData = res.rows
                    this.tablePage.total = res.total
                })
            },
            /** 搜索按钮操作 */
            handleQuery() {
                this.queryParams.pageNumber = 1
                this.searchPage()
            },
            /** 重置按钮操作 */
            resetQuery() {
                this.resetForm('queryForm')
                this.searchPage()
            },
            handleAdd() {
                this.currentId = undefined
                this.title = '新增'
                this.dialogOpen = true
            },
            handleUpdate(row) {
                this.title = '编辑'
                this.currentId = row.id
                this.dialogOpen = true
            },
            handleDelete(row) {
                this.$confirm(
                        '是否确认删除该条记录?',
                        '警告',
                        {
                            confirmButtonText: '确定',
                            cancelButtonText: '取消',
                            type: 'warning'
                        }
                ).then(() => {
                    return delById(row.id)
                }).then(() => {
                    this.searchPage()
                    this.msgSuccess('删除成功')
                }).catch(function () {
                    this.msgSuccess('删除成功')
                })
            },
            cancel() {
                this.dialogOpen = false
                this.searchPage()
            }
        }
    }
</script>

