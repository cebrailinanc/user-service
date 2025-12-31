package com.example.user_service.repository;

import com.example.user_service.entity.User; // ✅ DOĞRU IMPORT
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
// 📌 Veritabanı işlemleri burada yapılır
@Repository
// veri tabanı işlemleri
// JpaRepository sayesinde hazır metotlar gelir:
public interface UserRepository extends JpaRepository<User, Integer> {
}
