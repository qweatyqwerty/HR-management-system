CREATE TABLE IF NOT EXISTS employee (
    emp_id VARCHAR(10) PRIMARY KEY,
    emp_name VARCHAR(30) NOT NULL,
    gender VARCHAR(2),
    age INT,
    department VARCHAR(20),
    position VARCHAR(20),
    phone VARCHAR(15),
    email VARCHAR(50),
    address VARCHAR(100),
    hire_date DATE,
    status VARCHAR(10),
    torokuymd DATE,
    torokuhms TIME,
    koshinymd DATE,
    koshinhms TIME
);

CREATE TABLE IF NOT EXISTS department (
    dept_id VARCHAR(10) PRIMARY KEY,
    dept_name VARCHAR(30) NOT NULL,
    manager VARCHAR(30),
    employee_count INT DEFAULT 0,
    description VARCHAR(200),
    create_time DATE,
    update_time DATE
);
