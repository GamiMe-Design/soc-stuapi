package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository; 
public interface studentrepo extends JpaRepository<student, String>{ 
    
}
