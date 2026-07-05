package org.example.telerswebmanagerment.service;

import org.example.telerswebmanagerment.pojo.Dept;
import org.example.telerswebmanagerment.pojo.Result;

import java.time.LocalDateTime;
import java.util.List;

public interface DeptService {
    List<Dept> findAll();

    void deleteById(Integer id);

      void add(Dept dept);

    Dept selectById(Integer id);

    void update(Dept dept);
}
