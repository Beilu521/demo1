package com.beilu.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.beilu.demo.pojo.Dept;
import com.beilu.demo.pojo.Result;
import com.beilu.demo.service.DeptService;

import java.util.List;

@RestController
public class DeptController {
    @Autowired
    private DeptService deptService;
    
    @RequestMapping("/dept")
    public Result list(){
        System.out.println("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }
}
