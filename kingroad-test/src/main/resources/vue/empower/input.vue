<template>
    <div class="app-container">
        <el-row>
            <el-form ref="form" :model="form" :rules="rules" label-width="120px">
                                                                                                                                    <el-row>
                                <el-col>
                                    <el-form-item label="名称" prop="name">
                                        <el-input v-model="form.name" placeholder="请输入名称"/>
                                    </el-form-item>
                                </el-col>
                            </el-row>
                                                                                                <el-row>
                                <el-col>
                                    <el-form-item label="描述" prop="descrption">
                                        <el-input v-model="form.descrption" placeholder="请输入描述"/>
                                    </el-form-item>
                                </el-col>
                            </el-row>
                                                                                                <el-row>
                                <el-col>
                                    <el-form-item label="创建时间" prop="createTime">
                                        <el-input v-model="form.createTime" placeholder="请输入创建时间"/>
                                    </el-form-item>
                                </el-col>
                            </el-row>
                                                                                                <el-row>
                                <el-col>
                                    <el-form-item label="创建人" prop="createUser">
                                        <el-input v-model="form.createUser" placeholder="请输入创建人"/>
                                    </el-form-item>
                                </el-col>
                            </el-row>
                                                                            <el-form-item label="xx" prop="xx">
                    <el-select v-model="form.xx" placeholder="xx" clearable size="small">
                        <el-option
                                v-for="item in xxOptions"
                                :key="item.id"
                                :label="item.name"
                                :value="item.id"
                        />
                    </el-select>
                </el-form-item>
                <el-row>
                    <el-col>
                        <el-form-item label="描述" prop="description">
                            <el-input
                                    v-model="form.description"
                                    size="medium"
                                    type="textarea"
                                    :rows="2"
                                    placeholder="请输入内容"
                            />
                        </el-form-item>
                    </el-col>
                </el-row>

                <el-row>
                    <el-col align="middle">
                        <el-button type="primary" @click="submitForm">提 交</el-button>
                        <el-button @click="cancel">取 消</el-button>
                    </el-col>
                </el-row>
            </el-form>

        </el-row>
    </div>
</template>

<script>

    import {getById, saveData} from '@/api/meterage/empower'

    export default {
        name: 'EmpowerInput',
        components: {},
        props: {
            id: {
                type: String
            }
        },
        data() {
            return {
                xxOptions: [],
                // 表单参数
                form: {
                            id:undefined,
                            name:undefined,
                            descrption:undefined,
                            createTime:undefined,
                            createUser:undefined,
                    },
            // 表单校验
            rules: {
                                                                                                name:
                        [{required: true, message: '名称 不能为空', trigger: 'blur'}],
                                                                                descrption:
                        [{required: true, message: '描述 不能为空', trigger: 'blur'}],
                                                                                createTime:
                        [{required: true, message: '创建时间 不能为空', trigger: 'blur'}],
                                                                                createUser:
                        [{required: true, message: '创建人 不能为空', trigger: 'blur'}],
                                                }
        }
        },
        watch: {
        },
        created() {
            this.getById()
        },
        methods: {
            getById() {
                if (this.id !== undefined) {
                    getById(this.id).then((res) => {
                        if (res.success) {
                            let data = res.data
                                                            this.form.id = data.id
                                                            this.form.name = data.name
                                                            this.form.descrption = data.descrption
                                                            this.form.createTime = data.createTime
                                                            this.form.createUser = data.createUser
                                                    }
                    })
                }
            },
            /** 提交按钮 */
            submitForm: function () {
                this.$\refs['form'].validate((valid) => {
                    if (valid) {
                        saveData(this.form).then((response) => {
                            if (response.rtnCode === 200) {
                                this.msgSuccess('操作成功')
                                this.$\emit('cancel')
                            }
                        })
                    }
                })
            },
            // 取消按钮
            cancel() {
                this.$\emit('cancel')
            },
            // 表单重置
            reset() {
                this.form = {
                                    id:undefined,
                                    name:undefined,
                                    descrption:undefined,
                                    createTime:undefined,
                                    createUser:undefined,
                            }
                this.resetForm('form')
            }

        }
    }
</script>

