package com.lab.emp.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.lab.emp.dto.EmpQueryDTO;
import com.lab.emp.entity.Emp;

public interface EmpService extends IService<Emp> {

    Page<Emp> pageQuery(int page, int size, EmpQueryDTO query);
}
