package com.fpt.software.atm_system.service.impl;

import com.fpt.software.atm_system.dto.request.UserRegistrationRequest;
import com.fpt.software.atm_system.dto.request.UserUpdateRequestDTO;
import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.entity.User;
import com.fpt.software.atm_system.enums.UserStatus;
import com.fpt.software.atm_system.repository.userRepository;
import com.fpt.software.atm_system.service.iUserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements iUserService {

    private final userRepository userRepo;
    private final IDCardService idCardService;

    @Autowired
    public UserServiceImpl(IDCardService idCardService, userRepository userRepo){
        this.idCardService = idCardService;
        this.userRepo = userRepo;
    }

    @Override
    public User createUser(UserRegistrationRequest req) {
        User user = new User();
        user.setFullName(req.getFullName());
        user.setGender(req.getGender());
        user.setAddress(req.getAddress());
        user.setPhoneNumber(req.getPhoneNumber());
        user.setEmail(req.getEmail());
        user.setStatus(UserStatus.ACTIVE);

        return userRepo.save(user);
    }

    @Override
    @Transactional
    public User updateUser(String cardNumber, UserUpdateRequestDTO dto) {
        IDCard card = idCardService.findByCardNumber(cardNumber);

        User user = card.getUser();

        if (dto.getFullName() != null) user.setFullName(dto.getFullName());
        if (dto.getAddress() != null) user.setAddress(dto.getAddress());
        if (dto.getPhoneNumber() != null) user.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getEmail() != null) user.setEmail(dto.getEmail());

        return userRepo.save(user);
    }

    @Override
    public List<User> findAllUsers() {
        return userRepo.findAll();
    }
}
