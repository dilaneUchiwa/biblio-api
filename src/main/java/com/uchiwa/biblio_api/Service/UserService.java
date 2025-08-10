package com.uchiwa.biblio_api.service;

import com.uchiwa.biblio_api.model.*;
import com.uchiwa.biblio_api.repository.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(String username, String email, String password, Set<String> roles) {
        if (userRepository.existsByUsername(username) || userRepository.existsByEmail(email)) throw new IllegalArgumentException("User exists");
        Set<Role> rs = new HashSet<>();
        for (String r : roles) {
            Role role = roleRepository.findByName(r).orElseGet(() -> roleRepository.save(Role.builder().name(r).build()));
            rs.add(role);
        }
        User u = User.builder().username(username).email(email).password(passwordEncoder.encode(password)).enabled(true).roles(rs).build();
        return userRepository.save(u);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Not found"));
        List<SimpleGrantedAuthority> auth = u.getRoles().stream().map(r -> new SimpleGrantedAuthority("ROLE_" + r.getName())).toList();
        return new org.springframework.security.core.userdetails.User(u.getUsername(), u.getPassword(), u.isEnabled(), true, true, true, auth);
    }
}
