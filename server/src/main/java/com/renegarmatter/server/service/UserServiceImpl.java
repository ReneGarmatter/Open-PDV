package com.renegarmatter.server.service;

import com.renegarmatter.server.dto.UserDto;
import com.renegarmatter.server.model.Role;
import com.renegarmatter.server.model.User;
import com.renegarmatter.server.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.security.SecureRandom;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String PASSWORD_CHARS = "123456789";
    private static final int PASSWORD_LENGTH = 6;

    @Override
    public UserDto create(String username, Role role){
        String code = generateUserCode();
        String password = generatePassword();

        User newUser = new User(
                code,
                username,
                passwordEncoder.encode(password),
                role
        );
        User saved = userRepository.save(newUser);

        return new UserDto(saved);
    }

    @Override
    public User findEntityById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    @Override
    public UserDto findById(Long id){
        return new UserDto(findEntityById(id));
    }

    @Override
    public List<UserDto> findAll(){
        return UserDto.listToDto(userRepository.findAll());
    }

    @Override
    public void changePassword(Long id, String currentPassword, String newPassword){
        User user = findEntityById(id);
        if(!passwordEncoder.matches(currentPassword, user.getPasswordHash())){
            throw new IllegalArgumentException("Current password is incorrect");
        }
        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Override
    public void delete(Long id){
        userRepository.deleteById(id);
    }

    @Override
    public boolean adminExists(){
        return userRepository.existsByRole(Role.ADMIN);
    }

    // utils
    private String generateUserCode() {
        String code;
        do {
            code = String.format("%06d", RANDOM.nextInt(1_000_000));
        } while (userRepository.existsByUsername(code));
        return code;
    }

    private String generatePassword() {
        StringBuilder password = new StringBuilder(PASSWORD_LENGTH);
        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            password.append(PASSWORD_CHARS.charAt(RANDOM.nextInt(PASSWORD_CHARS.length())));
        }
        return password.toString();
    }
}
