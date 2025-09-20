package com.hemanta.redis_spring_boot_crud;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "employee", schema ="hemanta_redis_schema")
public class Employee implements Serializable {

    @Version
    private Long version; // Hibernate uses this to detect stale updates

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long salary;
    private Long phoneNum;
}