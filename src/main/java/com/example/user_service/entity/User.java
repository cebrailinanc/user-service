package com.example.user_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity // → Bu sınıf veritabanı tablosu
@Table(name = "users") // = users tablosu
public class User {

    @Id //→ Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //→ ID otomatik artar
    private Integer id;
    private String name;
    private String email;
    private String address;
}
