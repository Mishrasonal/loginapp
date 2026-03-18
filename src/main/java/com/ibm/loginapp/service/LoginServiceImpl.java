package com.ibm.loginapp.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ibm.loginapp.entity.User;
import com.ibm.loginapp.exception.EmailUpdateNotAllowedException;
import com.ibm.loginapp.exception.InvalidCredentialsException;
import com.ibm.loginapp.exception.UserNotFoundException;
import com.ibm.loginapp.repository.UserRepository;

@Service
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;

    public LoginServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public boolean validateUser(String emailId, String password) {
        User user = userRepository.findByEmailIdAndPassword(emailId, password);

        if (user == null) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        return true;
    }

    @Override
    @Transactional
    public User updateUser(User user) {
        User existing = userRepository.findByEmailId(user.getEmailId());

        if (existing == null) {
            throw new EmailUpdateNotAllowedException("Email id can't be updated");
        }

        existing.setFirstName(user.getFirstName());
        existing.setLastName(user.getLastName());
        existing.setPassword(user.getPassword());
        return userRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteUserByEmail(String emailId) {
        if (userRepository.findByEmailId(emailId) == null) {
            throw new UserNotFoundException("User not found with email: " + emailId);
        }
        userRepository.deleteByEmailId(emailId);
    }
}
