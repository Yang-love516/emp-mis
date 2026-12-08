-- EMP 员工管理系统：演示数据，所有人员均为虚构。
-- 执行前请先执行 sql/init.sql；脚本可重复执行，不会产生重复数据。
SET NAMES utf8mb4;
USE emp_mis;
START TRANSACTION;

INSERT IGNORE INTO dept (dept_name)
VALUES ('研发部'), ('市场部'), ('人力资源部'), ('财务部');

INSERT INTO emp (emp_name, gender, dept_id, post, salary, hire_date, status)
SELECT s.emp_name, s.gender, d.dept_id, s.post, s.salary, s.hire_date, s.status
FROM (
    SELECT '林晨' AS emp_name, '男' AS gender, '研发部' AS dept_name, 'Java 开发工程师' AS post, 12800.00 AS salary, DATE '2023-03-06' AS hire_date, 1 AS status
    UNION ALL
    SELECT '周宁', '女', '研发部', '前端开发工程师', 11500.00, DATE '2023-06-19', 1
    UNION ALL
    SELECT '许言', '男', '研发部', '测试工程师', 9800.00, DATE '2024-01-08', 1
    UNION ALL
    SELECT '宋妍', '女', '研发部', '产品经理', 14500.00, DATE '2022-09-15', 1
    UNION ALL
    SELECT '陈默', '男', '市场部', '市场专员', 8600.00, DATE '2024-02-26', 1
    UNION ALL
    SELECT '李清', '女', '市场部', '活动策划', 9300.00, DATE '2023-11-13', 1
    UNION ALL
    SELECT '顾明', '男', '市场部', '渠道经理', 13200.00, DATE '2022-05-23', 1
    UNION ALL
    SELECT '沈悦', '女', '市场部', '内容运营', 9100.00, DATE '2024-08-12', 0
    UNION ALL
    SELECT '何远', '男', '人力资源部', '招聘专员', 8200.00, DATE '2024-04-15', 1
    UNION ALL
    SELECT '王舒', '女', '人力资源部', '人事主管', 10900.00, DATE '2022-12-12', 1
    UNION ALL
    SELECT '赵琪', '女', '人力资源部', '培训专员', 8900.00, DATE '2023-10-09', 1
    UNION ALL
    SELECT '唐杰', '男', '人力资源部', '人事助理', 7200.00, DATE '2025-03-03', 0
    UNION ALL
    SELECT '陆乔', '女', '财务部', '会计', 10200.00, DATE '2023-02-20', 1
    UNION ALL
    SELECT '梁安', '男', '财务部', '出纳', 7900.00, DATE '2024-07-01', 1
    UNION ALL
    SELECT '叶欣', '女', '财务部', '财务分析师', 12300.00, DATE '2023-08-14', 1
    UNION ALL
    SELECT '程舟', '男', '财务部', '审计专员', 10800.00, DATE '2024-09-02', 1
) AS s
JOIN dept AS d ON d.dept_name = s.dept_name
WHERE NOT EXISTS (
    SELECT 1 FROM emp AS existing
    WHERE existing.emp_name = s.emp_name
      AND existing.dept_id = d.dept_id
      AND existing.post = s.post
      AND existing.hire_date = s.hire_date
);

SELECT ROW_COUNT() AS employees_inserted;
COMMIT;
