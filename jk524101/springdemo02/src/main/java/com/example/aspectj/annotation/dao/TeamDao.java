package com.example.aspectj.annotation.dao;

public interface TeamDao {
    public void race();
    public void add();
    public void delete();
    public void  select(int id);

    public String update(int id);
}
