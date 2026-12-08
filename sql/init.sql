-- EMP 员工管理系统：建库、建表脚本（MySQL 5.7 / 8.x 通用）
-- 执行方式：mysql -u root -p < sql/init.sql
SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS emp_mis
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_general_ci;
USE emp_mis;

CREATE TABLE IF NOT EXISTS dept (
    dept_id INT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '部门编号',
    dept_name VARCHAR(50) NOT NULL COMMENT '部门名称',
    PRIMARY KEY (dept_id),
    CONSTRAINT uk_dept_name UNIQUE (dept_name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '部门表';

CREATE TABLE IF NOT EXISTS emp (
    emp_id INT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '员工编号',
    emp_name VARCHAR(50) NOT NULL COMMENT '员工姓名',
    gender VARCHAR(10) NOT NULL COMMENT '性别',
    dept_id INT UNSIGNED NOT NULL COMMENT '所属部门编号',
    post VARCHAR(50) NOT NULL COMMENT '岗位',
    salary DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT '薪资（元）',
    hire_date DATE NOT NULL COMMENT '入职日期',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1 在职，0 离职',
    PRIMARY KEY (emp_id),
    INDEX idx_emp_name (emp_name),
    INDEX idx_emp_dept_id (dept_id),
    CONSTRAINT fk_emp_dept FOREIGN KEY (dept_id) REFERENCES dept (dept_id),
    CONSTRAINT chk_emp_salary CHECK (salary >= 0),
    CONSTRAINT chk_emp_status CHECK (status IN (0, 1))
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '员工表';

