package com.lab.emp.controller;

import com.lab.emp.common.Result;
import com.lab.emp.entity.Emp;
import com.lab.emp.service.EmpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emps")
public class EmpController {

    private final EmpService empService;

    public EmpController(EmpService empService) {
        this.empService = empService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Result<Emp>> findById(@PathVariable("id") Long id) {
        Emp emp = empService.getById(id);
        if (emp == null) {
            return ResponseEntity.status(404).body(Result.fail(404, "员工不存在"));
        }
        return ResponseEntity.ok(Result.ok(emp));
    }
}
