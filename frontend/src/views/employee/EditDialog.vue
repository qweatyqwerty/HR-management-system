<template>
  <div>
    <el-dialog :title="from === 'add' ? '员工信息登记' : '员工信息变更'" :visible.sync="visible" width="800px" :close-on-click-modal="false" @close="handleCancel">
      <el-form ref="setForm" size="small" :model="setForm" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="员工编号" :error="formErrors.empId" required>
              <el-input v-if="from==='add'" v-model="setForm.empId" placeholder="员工编号"></el-input>
              <div v-else>{{ data.empId }}</div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名" :error="formErrors.empName" required>
              <el-input v-model="setForm.empName" placeholder="姓名"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="性别">
              <el-select v-model="setForm.gender" placeholder="请选择" style="width: 100%">
                <el-option label="男" value="男"></el-option>
                <el-option label="女" value="女"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年龄">
              <el-input v-model.number="setForm.age" placeholder="年龄" type="number" min="18" max="100"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="部门">
              <el-select v-model="setForm.department" placeholder="请选择" style="width: 100%">
                <el-option label="技术部" value="技术部"></el-option>
                <el-option label="人事部" value="人事部"></el-option>
                <el-option label="财务部" value="财务部"></el-option>
                <el-option label="市场部" value="市场部"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职位">
              <el-input v-model="setForm.position" placeholder="职位"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="手机号">
              <el-input v-model="setForm.phone" placeholder="手机号"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="邮箱">
              <el-input v-model="setForm.email" placeholder="邮箱"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="地址">
              <el-input v-model="setForm.address" placeholder="地址"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="入职日期">
              <el-date-picker
                v-model="setForm.hireDate"
                type="date"
                placeholder="请选择"
                value-format="yyyy-MM-dd"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="在职状态">
              <el-select v-model="setForm.status" placeholder="请选择" style="width: 100%">
                <el-option label="在职" value="在职"></el-option>
                <el-option label="离职" value="离职"></el-option>
                <el-option label="休假" value="休假"></el-option>
              </el-select>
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
import { addEmployee, updateEmployee } from './api'

export default {
  name: 'EditDialog',
  props: {
    visible: {
      type: Boolean,
      required: true,
      default: false
    },
    data: {
      type: Object,
      required: true
    },
    from: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      setForm: {
        empId: '',
        empName: '',
        gender: '男',
        age: null,
        department: '',
        position: '',
        phone: '',
        email: '',
        address: '',
        hireDate: '',
        status: '在职'
      },
      formErrors: {
        empId: '',
        empName: ''
      },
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
              empId: this.data.empId || '',
              empName: this.data.empName || '',
              gender: this.data.gender || '男',
              age: this.data.age || null,
              department: this.data.department || '',
              position: this.data.position || '',
              phone: this.data.phone || '',
              email: this.data.email || '',
              address: this.data.address || '',
              hireDate: this.data.hireDate || '',
              status: this.data.status || '在职'
            }
          } else {
            this.setForm = {
              empId: '',
              empName: '',
              gender: '男',
              age: null,
              department: '',
              position: '',
              phone: '',
              email: '',
              address: '',
              hireDate: '',
              status: '在职'
            }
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
      this.formErrors = {
        empId: '',
        empName: ''
      }
    },
    validateForm() {
      let isValid = true
      if ((!this.setForm.empId || this.setForm.empId.trim() === '') && this.from === 'add') {
        this.formErrors.empId = '员工编号必填'
        isValid = false
      } else {
        this.formErrors.empId = ''
      }
      if (!this.setForm.empName || this.setForm.empName.trim() === '') {
        this.formErrors.empName = '姓名必填'
        isValid = false
      } else {
        this.formErrors.empName = ''
      }
      return isValid
    },
    async handleOk() {
      if (!this.validateForm()) {
        return
      }
      try {
        this.loading = true
        const payload = {
          empId: this.from === 'add' ? this.setForm.empId : this.data.empId,
          empName: this.setForm.empName,
          gender: this.setForm.gender,
          age: this.setForm.age ? String(this.setForm.age) : '',
          department: this.setForm.department,
          position: this.setForm.position,
          phone: this.setForm.phone,
          email: this.setForm.email,
          address: this.setForm.address,
          hireDate: this.setForm.hireDate,
          status: this.setForm.status
        }
        if (this.from === 'add') {
          await addEmployee(payload)
          this.$message.success('登记成功！')
        } else if (this.from === 'edit') {
          await updateEmployee(payload)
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
