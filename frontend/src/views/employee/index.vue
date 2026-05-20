<template>
  <div class="page-container">
    <el-card class="search-card" shadow="never">
      <div slot="header">
        <span>查询条件</span>
      </div>
      <el-form size="small" :model="searchForm" label-width="90px">
        <el-row>
          <el-col :span="5">
            <el-form-item label="员工编号">
              <el-input v-model="searchForm.empId" placeholder="员工编号" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="5">
            <el-form-item label="姓名">
              <el-input v-model="searchForm.empName" placeholder="姓名" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="5">
            <el-form-item label="部门">
              <el-select v-model="searchForm.department" placeholder="请选择" clearable style="width: 100%">
                <el-option label="技术部" value="技术部"></el-option>
                <el-option label="人事部" value="人事部"></el-option>
                <el-option label="财务部" value="财务部"></el-option>
                <el-option label="市场部" value="市场部"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="5" class="align-center">
            <el-button size="small" type="primary" icon="el-icon-search" @click="handleSearch">查询</el-button>
            <el-button size="small" icon="el-icon-refresh" @click="handleReset">重置</el-button>
          </el-col>
        </el-row>
      </el-form>
    </el-card>

    <el-card class="table-card" shadow="never">
      <div slot="header">
        <span>员工列表</span>
        <div class="header-right">
          <el-upload :multiple="false" accept=".csv" action="#" :before-upload="handleUpload" :show-file-list="false" class="pr-10">
            <el-button size="small" type="primary" plain><i class="el-icon-upload2"></i> 上传CSV</el-button>
          </el-upload>
          <el-button type="primary" icon="el-icon-plus" size="small" @click="handleAdd">登记</el-button>
          <el-button type="primary" icon="el-icon-edit" size="small" :disabled="multipleSelection.length !== 1" @click="handleEdit">变更</el-button>
          <el-button type="danger" icon="el-icon-delete" size="small" :disabled="multipleSelection.length === 0" @click="handleDelete">删除</el-button>
        </div>
      </div>

      <el-table
        :data="tableData"
        v-loading="loading"
        style="width: 100%"
        @selection-change="handleSelectionChange"
        border
        stripe
        highlight-current-row
      >
        <el-table-column type="selection" width="55" align="center"></el-table-column>
        <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
        <el-table-column prop="empId" label="员工编号" align="center" width="100"></el-table-column>
        <el-table-column prop="empName" label="姓名" align="center" width="100"></el-table-column>
        <el-table-column prop="gender" label="性别" align="center" width="70"></el-table-column>
        <el-table-column prop="age" label="年龄" align="center" width="70"></el-table-column>
        <el-table-column prop="department" label="部门" align="center" width="100"></el-table-column>
        <el-table-column prop="position" label="职位" align="center" width="120"></el-table-column>
        <el-table-column prop="phone" label="手机号" align="center" width="130"></el-table-column>
        <el-table-column prop="email" label="邮箱" align="center" width="180"></el-table-column>
        <el-table-column prop="address" label="地址" align="center" show-overflow-tooltip></el-table-column>
        <el-table-column prop="hireDate" label="入职日期" align="center" width="110"></el-table-column>
        <el-table-column prop="status" label="状态" align="center" width="80">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '在职' ? 'success' : scope.row.status === '离职' ? 'danger' : 'warning'" size="mini">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-if="total > 0"
        :current-page.sync="currentPage"
        :page-size="pageSize"
        :page-sizes="[50, 100, 200]"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        class="pagination"
      />
    </el-card>

    <edit-dialog :visible="editDialogVisible" :data="data" :from="from" @cancel="editDialogVisible = false" @ok="handleSuccess" />
  </div>
</template>

<script>
import EditDialog from './EditDialog.vue'
import { searchEmployee, searchOneEmployee, deleteEmployees, uploadCsv } from './api'

export default {
  name: 'EmployeeMaster',
  components: { EditDialog },
  data() {
    return {
      searchForm: {
        empId: '',
        empName: '',
        department: ''
      },
      loading: false,
      tableData: [],
      total: 0,
      currentPage: 1,
      multipleSelection: [],
      editDialogVisible: false,
      data: {},
      from: '',
      pageSize: 50,
      searchFlg: false,
      searchParams: {}
    }
  },
  methods: {
    handleSearch() {
      this.currentPage = 1
      this.searchParams = {
        empId: this.searchForm.empId,
        empName: this.searchForm.empName,
        department: this.searchForm.department
      }
      this.fetchData()
    },
    handleReset() {
      this.searchForm = { empId: '', empName: '', department: '' }
      this.handleSearch()
    },
    async fetchData() {
      try {
        this.loading = true
        const params = {
          ...this.searchParams,
          page: this.currentPage,
          pageSize: this.pageSize
        }
        const res = await searchEmployee(params)
        this.tableData = res.rows || []
        this.total = parseInt(res.total) || 0
        this.searchFlg = true
      } catch (error) {
        this.$message.error('查询失败')
        console.error('查询失败', error)
      } finally {
        this.loading = false
      }
    },
    handleSizeChange(val) {
      this.pageSize = val
      this.currentPage = 1
      this.fetchData()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.fetchData()
    },
    handleSelectionChange(val) {
      this.multipleSelection = val
    },
    handleAdd() {
      this.editDialogVisible = true
      this.data = {}
      this.from = 'add'
    },
    handleEdit() {
      if (this.multipleSelection.length !== 1) {
        this.$message({ message: '请选择一条记录', type: 'warning' })
        return
      }
      this.loading = true
      const selectedItem = this.multipleSelection[0]
      searchOneEmployee({ empId: selectedItem.empId }).then(res => {
        const tableData = res.rows[0]
        this.data = {
          empId: selectedItem.empId,
          empName: tableData.empName,
          gender: tableData.gender,
          age: tableData.age,
          department: tableData.department,
          position: tableData.position,
          phone: tableData.phone,
          email: tableData.email,
          address: tableData.address,
          hireDate: tableData.hireDate,
          status: tableData.status
        }
        this.from = 'edit'
        this.editDialogVisible = true
      }).catch(error => {
        this.$message.error('获取数据失败')
        console.error(error)
      }).finally(() => {
        this.loading = false
      })
    },
    handleDelete() {
      if (this.multipleSelection.length === 0) {
        this.$message({ message: '请至少选择一条记录', type: 'warning' })
        return
      }
      this.$confirm('确认删除选中的记录?', '警告', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async() => {
        try {
          const idsToDelete = this.multipleSelection.map(item => item.empId)
          await deleteEmployees(idsToDelete)
          this.$message({ type: 'success', message: '删除成功' })
          await this.fetchData()
          this.multipleSelection = []
        } catch (error) {
          console.error('删除过程中发生错误', error)
        }
      }).catch(() => {})
    },
    handleUpload(file) {
      const fd = new FormData()
      fd.append('file', file)
      uploadCsv(fd).then(res => {
        this.$message({ type: 'success', message: '上传成功' })
        this.fetchData()
      }).catch(error => {
        this.$message.error('上传失败')
        console.error(error)
      })
    },
    handleSuccess() {
      this.editDialogVisible = false
      this.multipleSelection = []
      this.fetchData()
    }
  }
}
</script>

<style scoped>
.page-container {
  padding: 0;
}
.search-card {
  margin-bottom: 16px;
  border-radius: 8px;
}
.table-card {
  border-radius: 8px;
}
.header-right {
  display: flex;
  align-items: center;
  gap: 8px;
}
.pr-10 {
  padding-right: 10px;
}
.align-center {
  text-align: center;
}
.pagination {
  margin-top: 16px;
  text-align: right;
}
</style>
