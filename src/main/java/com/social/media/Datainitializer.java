package com.social.media;

import com.social.media.models.Post;
import com.social.media.models.Profile;
import com.social.media.models.SocialGroup;
import com.social.media.models.User;
import com.social.media.repositories.PostRepository;
import com.social.media.repositories.SocialGroupRepository;
import com.social.media.repositories.SocialProfileRepository;
import com.social.media.repositories.SocialUserRepository;
import com.social.media.services.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashSet;

@Configuration
public class Datainitializer {
    @Autowired
    private  SocialUserRepository userRepo;
    @Autowired
    private  SocialProfileRepository profileRepo;
    @Autowired
    private PostRepository postRepo;
    @Autowired
    private SocialGroupRepository socialGroupRepo;

    @Bean
    public CommandLineRunner initializeData(){
        return args -> {
            User user1 = new User();
            User user2 = new User();

            Profile profile1 = new Profile();
            Profile profile2 = new Profile();


            profile1.setUser(user1);
            profile2.setUser(user2);

            userRepo.save(user1);
            userRepo.save(user2);

            profileRepo.save(profile1);
            profileRepo.save(profile2);

            Post post1=new Post();
            Post post2=new Post();
            Post post3=new Post();
            Post post4=new Post();

            post1.setSocialUser(user1);
            post2.setSocialUser(user1);
            post3.setSocialUser(user2);
            post4.setSocialUser(user2);

            postRepo.save(post1);
            postRepo.save(post2);
            postRepo.save(post3);
            postRepo.save(post4);

            SocialGroup socialGroup1=new SocialGroup();
            SocialGroup socialGroup2=new SocialGroup();

            socialGroupRepo.save(socialGroup1);
            socialGroupRepo.save(socialGroup2);
            HashSet<SocialGroup> set=new HashSet<>();
            set.add(socialGroup1);
            set.add(socialGroup2);

            user1.setSocialGroups(set);
            user2.setSocialGroups(new HashSet<>(set));
            userRepo.save(user1);
            userRepo.save(user2);
        };
    }
}
