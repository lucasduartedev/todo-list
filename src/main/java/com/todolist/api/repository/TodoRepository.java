package com.todolist.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todolist.api.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{
    
}
