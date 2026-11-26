package com.lab.emp.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lab.emp.common.BusinessException;
import com.lab.emp.common.Result;
import com.lab.emp.dto.EmpQueryDTO;
import com.lab.emp.entity.Emp;
import com.lab.emp.service.EmpService;
import java.util.List;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emps")
public class EmpController {

    private final EmpService empService;

    public EmpController(EmpService empService) {
        this.empService = empService;
    }

    @PostMapping
    public ResponseEntity<Result<Void>> add(@Valid @RequestBody Emp emp, BindingResult errors) {
        if (errors.hasErrors()) {
            return failure(HttpStatus.BAD_REQUEST, errors.getFieldErrors().get(0).getDefaultMessage());
        }
        if (emp.getEmpId() != null) {
            return failure(HttpStatus.BAD_REQUEST, "新增员工时无需提供编号");
        }
        return empService.save(emp)
                ? ResponseEntity.ok(Result.ok(null))
                : failure(HttpStatus.INTERNAL_SERVER_ERROR, "新增员工失败");
    }

    @PutMapping
    public ResponseEntity<Result<Void>> update(@RequestBody Emp emp) {
        if (emp.getEmpId() == null || emp.getEmpId() < 1) {
            return failure(HttpStatus.BAD_REQUEST, "员工编号必须大于 0");
        }
        return empService.updateById(emp)
                ? ResponseEntity.ok(Result.ok(null))
                : failure(HttpStatus.NOT_FOUND, "员工不存在");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Result<Void>> delete(@PathVariable("id") Long id) {
        return empService.removeById(id)
                ? ResponseEntity.ok(Result.ok(null))
                : failure(HttpStatus.NOT_FOUND, "员工不存在");
    }

    @DeleteMapping
    public ResponseEntity<Result<Void>> deleteBatch(@RequestBody List<Long> ids) {
        if (ids.isEmpty() || ids.stream().anyMatch(id -> id == null || id < 1)) {
            return failure(HttpStatus.BAD_REQUEST, "请提供有效的员工编号列表");
        }
        return empService.removeByIds(ids)
                ? ResponseEntity.ok(Result.ok(null))
                : failure(HttpStatus.NOT_FOUND, "没有找到待删除的员工");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Result<Emp>> findById(@PathVariable("id") Long id) {
        Emp emp = empService.getById(id);
        if (emp == null) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "员工不存在");
        }
        return ResponseEntity.ok(Result.ok(emp));
    }

    @GetMapping
    public ResponseEntity<Result<Page<Emp>>> page(
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            EmpQueryDTO query) {
        if (page < 1 || size < 1) {
            return failure(HttpStatus.BAD_REQUEST, "页码和每页条数必须大于 0");
        }
        return ResponseEntity.ok(Result.ok(empService.pageQuery(page, size, query)));
    }

    private static <T> ResponseEntity<Result<T>> failure(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Result.fail(status.value(), message));
    }
}
