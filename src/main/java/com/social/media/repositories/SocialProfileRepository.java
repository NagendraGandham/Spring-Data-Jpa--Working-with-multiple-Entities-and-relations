package com.social.media.repositories;

import com.social.media.models.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialProfileRepository extends JpaRepository<Profile,Long> {
}
