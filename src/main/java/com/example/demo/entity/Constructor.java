package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "constructors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Constructor {
    @Id
    @Column(name = "constructor_id")
    private Integer constructorId;

    @Column(name = "constructor_ref")
    private String constructorRef;

    private String name;
    private String nationality;
    private String url;
}