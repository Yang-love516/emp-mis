# EMP 员工管理系统

《Java 框架技术（一）》实验二。项目基于 Spring MVC、Spring、MyBatis-Plus 和 MySQL，提供员工查询、条件分页、增删改和 Session 登录。

## 本地部署

1. 在 MySQL 执行 [初始化脚本](sql/init.sql)。需要体验数据时，再执行 [演示数据脚本](sql/demo-data.sql)。
2. 在 Tomcat 启动环境中配置 EMP_LOGIN_USERNAME、EMP_LOGIN_PASSWORD、EMP_JDBC_USERNAME 和 EMP_JDBC_PASSWORD。数据库默认连接本机 3306 的 emp_mis，可用 EMP_JDBC_URL 覆盖。
3. 执行 mvn clean package，生成 target/emp-mis.war。
4. Tomcat 9 可直接部署该 WAR。使用 Tomcat 10.1 时，先用 [Apache Jakarta EE 迁移工具](https://github.com/apache/tomcat-jakartaee-migration) 转换 WAR，再部署转换产物，应用上下文设为 /emp-mis。

若 Tomcat 的 HTTP 端口是 8081，访问 http://localhost:8081/emp-mis/static/index.html 。页面默认使用当前部署的后端地址。