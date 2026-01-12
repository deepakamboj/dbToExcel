package com.ApachePOI.DBToExcel.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Student {
    @Id
    int id;
    String name;
    int age;
}
