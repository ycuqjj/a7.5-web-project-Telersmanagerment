package org.example.telerswebmanagerment.mapper;

import org.apache.ibatis.annotations.*;
import org.example.telerswebmanagerment.pojo.Dept;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface DeptMapper {
    @Results({
            @Result(column = "create-time",property = "createTime"),
            @Result(column = "update_time",property = "updateTime")
    })

@Select("SELECT id,name,create_time,update_time from dept order by update_time DESC ")
    List<Dept> findAll();

@Delete("DELETE FROM dept WHERE id=#{id}")
    public void deleteById(int id);

@Insert("INSERT INTO dept ( name, create_time, update_time) VALUES (#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);

@Select("SELECT *FROM dept WHERE id=#{id}")
    Dept selectById(Integer id);

@Update("UPDATE dept set name = #{name} , update_time = #{updateTime} where id=#{id}")
    void update(Dept dept);
}

//根据id更新部门数据
//update dept set name='' ,update_time=''where id=''
