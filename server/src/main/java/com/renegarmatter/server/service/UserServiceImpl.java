package com.renegarmatter.server.service;

import com.renegarmatter.server.dto.UserDto;
import com.renegarmatter.server.model.Role;
import com.renegarmatter.server.model.User;
import com.renegarmatter.server.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private static final SecureRandom RANDOM = new SecureRandom();

    @Override
    public UserDto create(String username, Set<Role> roles, String password){
        String code = generateUserCode();
        User newUser = new User(
                code,
                username,
                passwordEncoder.encode(password),
                roles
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
        return userRepository.existsByRolesContaining(Role.ADMIN);
    }

    @Override
    public boolean userExists(String username){ return userRepository.existsByUsername(username);}

    // utils
    private String generateUserCode() {
        String code;
        do {
            code = String.format("%04d", RANDOM.nextInt(10_000));
        } while (userRepository.existsByUsername(code));
        return code;
    }
}
