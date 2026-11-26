package com.lab.emp.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lab.emp.common.BusinessException;
import com.lab.emp.dto.EmpQueryDTO;
import com.lab.emp.entity.Emp;
import com.lab.emp.mapper.EmpMapper;
import com.lab.emp.service.EmpService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class EmpServiceImpl extends ServiceImpl<EmpMapper, Emp> implements EmpService {

    @Override
    public Page<Emp> pageQuery(int page, int size, EmpQueryDTO query) {
        if (page < 1 || size < 1) {
            throw new BusinessException(HttpStatus.BAD_REQUEST, "页码和每页条数必须大于 0");
        }

        LambdaQueryWrapper<Emp> wrapper = new LambdaQueryWrapper<>();
        if (query != null) {
            if (StringUtils.hasText(query.getName())) {
                wrapper.like(Emp::getEmpName, query.getName().trim());
            }
            if (StringUtils.hasText(query.getGender())) {
                wrapper.eq(Emp::getGender, query.getGender().trim());
            }
            if (query.getDeptId() != null) {
                wrapper.eq(Emp::getDeptId, query.getDeptId());
            }
        }
        wrapper.orderByDesc(Emp::getEmpId);
        return baseMapper.selectPage(new Page<>(page, size), wrapper);
    }
}
