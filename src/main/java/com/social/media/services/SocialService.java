package com.social.media.services;


import com.social.media.models.User;
import com.social.media.repositories.SocialUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    @Autowired
    SocialUserRepository socialUserRepository;

    public List<User> getAllUsers() {
        return socialUserRepository.findAll();
    }

    public User saveUser(User user) {
        user.getSocialProfile().setUser(user);
        return socialUserRepository.save(user);
    }
}
