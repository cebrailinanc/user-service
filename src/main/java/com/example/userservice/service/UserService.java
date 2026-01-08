package com.example.userservice.service;

import com.example.userservice.dto.UserRequest;
import com.example.userservice.entity.User;


import com.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Bu sınıfın Service katmanı olduğunu söyledik
// iş mantığı burdadır
public class UserService {

    // 📌 Service → Repository ile konuşur.
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 📌 Veritabanındaki tüm kullanıcıları listeledik.
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 📌 ID’ye Göre User Getirme.
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User bulunamadı"));

    }

    // 📌 User Ekleme (POST)
    // Yeni bir user aldık
    // Veritabanına kaydettik
    public User createUser(UserRequest user) {
        User userEntity = new User();
        userEntity.setName(user.getName());
        userEntity.setEmail(user.getEmail());
        userEntity.setAddress(user.getAddress());
        return userRepository.save(userEntity);
    }


    // 📌 User Güncelleme (PUT)
    // Güncellenecek user’ın id’sini aldık
    public User updateUser(Integer id, User NewUser) {
        // Önce user var mı diye kontrol ettik
        User user = getUserById(id);
        // Eski user’ın alanlarını Yeni gelen değerlerle değiştirdik.
        user.setName(NewUser.getName());
        user.setEmail(NewUser.getEmail());
        user.setAddress(NewUser.getAddress());
        return userRepository.save(user);
    }


    // 📌 User Silme (DELETE)

    // Silinecek user’ın id’sini aldık
    public void deleteUser(Integer id) {
        // Veritabanından user’ı sildik
        userRepository.deleteById(id);

    }

}
