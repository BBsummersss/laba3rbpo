package com.example.shelter.repository;
import com.example.shelter.model.User; import org.springframework.stereotype.Repository; import java.util.List;
@Repository public class UserRepository { private final UserJpaRepository dao; public UserRepository(UserJpaRepository dao){this.dao=dao;} public List<User> findAll(){return dao.findAll();} public User findById(Long id){return dao.findById(id).orElse(null);} public User save(User x){return dao.save(x);} public void deleteById(Long id){dao.deleteById(id);} }
