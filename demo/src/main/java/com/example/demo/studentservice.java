package com.example.demo;

import java.util.List; 
public interface studentservice { 
    student save(student student); 
    List<student> getAll(); 
    student getById(String id); 
    student update(String id, student student); 
    void delete(String id);
}
