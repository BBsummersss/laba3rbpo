package com.example.shelter.service;

import com.example.shelter.model.AdoptionApplication;
import com.example.shelter.model.User;
import com.example.shelter.repository.AdoptionApplicationRepository;
import com.example.shelter.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AdoptionApplicationRepository applicationRepository;
    @Autowired
    private AdoptionApplicationService applicationService;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        User user = userRepository.findById(id);
        if (user == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден");
        return user;
    }

    @Transactional
    public User create(User data) {
        if (data.getName() == null || data.getName().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Не указано имя");
        User user = new User();
        user.setName(data.getName());
        user.setEmail(data.getEmail());
        return userRepository.save(user);
    }

    @Transactional
    public User update(Long id, User data) {
        User user = getById(id);
        if (data.getName() != null && data.getName().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Имя не может быть пустым");
        if (data.getName() != null) user.setName(data.getName());
        if (data.getEmail() != null) user.setEmail(data.getEmail());
        return user;
    }

    @Transactional
    public void delete(Long id) {
        getById(id);
        // удаляем заявки этого пользователя (вместе с актами передачи)
        for (AdoptionApplication a : applicationRepository.findByApplicantId(id)) {
            applicationService.delete(a.getId());
        }
        userRepository.deleteById(id);
    }
}
