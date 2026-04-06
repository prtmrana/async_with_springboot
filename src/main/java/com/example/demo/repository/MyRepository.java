package com.example.demo.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.entity.MyEntity;

public interface MyRepository extends CrudRepository<MyEntity, Long>{

}
