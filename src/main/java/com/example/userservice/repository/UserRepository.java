package com.example.userservice.repository;

import com.example.userservice.entity.User; // ✅ DOĞRU IMPORT
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
// 📌 Veritabanı işlemleri burada yapılır
@Repository
// veri tabanı işlemleri
// JpaRepository sayesinde hazır metotlar gelir:
public interface UserRepository extends JpaRepository<User, Integer> {
}
