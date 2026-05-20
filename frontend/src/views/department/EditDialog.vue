<template>
  <div>
    <el-dialog :title="from === 'add' ? '部门信息登记' : '部门信息变更'" :visible.sync="visible" width="600px" :close-on-click-modal="false" @close="handleCancel">
      <el-form ref="setForm" size="small" :model="setForm" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="部门编号" :error="formErrors.deptId" required>
              <el-input v-if="from==='add'" v-model="setForm.deptId" placeholder="部门编号"></el-input>
              <div v-else>{{ data.deptId }}</div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="部门名称" :error="formErrors.deptName" required>
              <el-input v-model="setForm.deptName" placeholder="部门名称"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="负责人">
              <el-input v-model="setForm.manager" placeholder="负责人"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="人数">
              <el-input v-model.number="setForm.employeeCount" placeholder="人数" type="number" min="0"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="描述">
              <el-input v-model="setForm.description" type="textarea" :rows="3" placeholder="部门描述"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button size="small" @click="handleCancel">取消</el-button>
        <el-button size="small" type="primary" @click="handleOk">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { addDepartment, updateDepartment } from './api'

export default {
  name: 'EditDialog',
  props: {
    visible: { type: Boolean, required: true, default: false },
    data: { type: Object, required: true },
    from: { type: String, default: '' }
  },
  data() {
    return {
      setForm: {
        deptId: '',
        deptName: '',
        manager: '',
        employeeCount: 0,
        description: ''
      },
      formErrors: { deptId: '', deptName: '' },
      loading: false
    }
  },
  watch: {
    visible: {
      handler(newVal) {
        if (newVal) {
          this.clearErrors()
          if (this.from === 'edit') {
            this.setForm = {
              deptId: this.data.deptId || '',
              deptName: this.data.deptName || '',
              manager: this.data.manager || '',
              employeeCount: this.data.employeeCount || 0,
              description: this.data.description || ''
            }
          } else {
            this.setForm = { deptId: '', deptName: '', manager: '', employeeCount: 0, description: '' }
          }
          this.$nextTick(() => {
            this.$refs.setForm?.clearValidate()
          })
        }
      },
      immediate: true
    }
  },
  methods: {
    clearErrors() {
      this.formErrors = { deptId: '', deptName: '' }
    },
    validateForm() {
      let isValid = true
      if ((!this.setForm.deptId || this.setForm.deptId.trim() === '') && this.from === 'add') {
        this.formErrors.deptId = '部门编号必填'
        isValid = false
      } else {
        this.formErrors.deptId = ''
      }
      if (!this.setForm.deptName || this.setForm.deptName.trim() === '') {
        this.formErrors.deptName = '部门名称必填'
        isValid = false
      } else {
        this.formErrors.deptName = ''
      }
      return isValid
    },
    async handleOk() {
      if (!this.validateForm()) return
      try {
        this.loading = true
        const payload = {
          deptId: this.from === 'add' ? this.setForm.deptId : this.data.deptId,
          deptName: this.setForm.deptName,
          manager: this.setForm.manager,
          employeeCount: this.setForm.employeeCount ? String(this.setForm.employeeCount) : '0',
          description: this.setForm.description
        }
        if (this.from === 'add') {
          await addDepartment(payload)
          this.$message.success('登记成功！')
        } else {
          await updateDepartment(payload)
          this.$message.success('变更成功！')
        }
        this.$emit('ok')
      } catch (error) {
        this.$message.error(this.from === 'add' ? '登记失败' : '变更失败')
        console.error(error)
      } finally {
        this.loading = false
      }
    },
    handleCancel() {
      this.$emit('cancel')
    }
  }
}
</script>
