package com.example.demo;

import jakarta.persistence.*; 
import lombok.AllArgsConstructor; 
import lombok.Data; 
import lombok.Getter; 
import lombok.NoArgsConstructor; 
import lombok.Setter; 

@Data 
@Entity 
@Getter 
@Setter 
@Table(name = "student") 
@AllArgsConstructor 
@NoArgsConstructor 
public class student {
    @Id
    private String id;
    private String name;
    private String email;
    private Integer age;
 }