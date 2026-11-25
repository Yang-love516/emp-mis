CREATE DATABASE IF NOT EXISTS emp_mis CHARACTER SET utf8mb4;
USE emp_mis;

CREATE TABLE IF NOT EXISTS dept (
    dept_id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    dept_name VARCHAR(50) NOT NULL,
    PRIMARY KEY (dept_id),
    CONSTRAINT uk_dept_name UNIQUE (dept_name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS emp (
    emp_id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    emp_name VARCHAR(50) NOT NULL,
    gender VARCHAR(10) NOT NULL,
    dept_id INT UNSIGNED NOT NULL,
    post VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    hire_date DATE NOT NULL,
    status TINYINT NOT NULL DEFAULT 1 COMMENT '1: active, 0: inactive',
    PRIMARY KEY (emp_id),
    INDEX idx_emp_name (emp_name),
    INDEX idx_emp_dept_id (dept_id),
    CONSTRAINT fk_emp_dept FOREIGN KEY (dept_id) REFERENCES dept (dept_id),
    CONSTRAINT chk_emp_salary CHECK (salary >= 0),
    CONSTRAINT chk_emp_status CHECK (status IN (0, 1))
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

