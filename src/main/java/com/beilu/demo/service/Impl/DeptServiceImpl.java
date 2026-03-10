package com.beilu.demo.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.beilu.demo.mapper.DeptMapper;
import com.beilu.demo.pojo.Dept;
import com.beilu.demo.service.DeptService;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;
    
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }
   
}
