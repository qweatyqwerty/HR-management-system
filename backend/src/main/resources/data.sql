INSERT INTO employee (emp_id, emp_name, gender, age, department, position, phone, email, address, hire_date, status, torokuymd, torokuhms, koshinymd, koshinhms) VALUES
('E0001', '张三', '男', 28, '技术部', '软件工程师', '13800138001', 'zhangsan@example.com', '北京市海淀区中关村1号', '2021-03-15', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME),
('E0002', '李四', '女', 32, '人事部', '人事经理', '13900139002', 'lisi@example.com', '上海市浦东新区陆家嘴2号', '2019-07-01', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME),
('E0003', '王五', '男', 25, '技术部', '前端开发', '13700137003', 'wangwu@example.com', '深圳市南山区科技园3号', '2022-06-20', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME),
('E0004', '赵六', '女', 30, '财务部', '会计主管', '13600136004', 'zhaoliu@example.com', '杭州市西湖区文三路4号', '2020-01-10', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME),
('E0005', '孙七', '男', 35, '市场部', '市场总监', '13500135005', 'sunqi@example.com', '广州市天河区珠江新城5号', '2018-05-08', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME),
('E0006', '周八', '女', 26, '技术部', '测试工程师', '13300133006', 'zhouba@example.com', '成都市高新区天府大道6号', '2023-09-01', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME),
('E0007', '吴九', '男', 29, '市场部', '销售主管', '13200132007', 'wujiu@example.com', '南京市玄武区珠江路7号', '2020-11-15', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME),
('E0008', '郑十', '女', 31, '人事部', '招聘专员', '13100131008', 'zhengshi@example.com', '武汉市洪山区光谷大道8号', '2021-05-20', '在职', CURRENT_DATE, CURRENT_TIME, CURRENT_DATE, CURRENT_TIME);

INSERT INTO department (dept_id, dept_name, manager, employee_count, description, create_time, update_time) VALUES
('D001', '技术部', '张三', 3, '负责公司产品研发、技术架构设计与系统维护', CURRENT_DATE, CURRENT_DATE),
('D002', '人事部', '李四', 2, '负责人员招聘、培训、绩效考核与员工关系管理', CURRENT_DATE, CURRENT_DATE),
('D003', '财务部', '赵六', 1, '负责公司财务核算、预算管理与税务申报', CURRENT_DATE, CURRENT_DATE),
('D004', '市场部', '孙七', 2, '负责市场推广、客户拓展与品牌运营', CURRENT_DATE, CURRENT_DATE);
