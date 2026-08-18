package com.social.media.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @OneToOne()
    @JoinColumn(name="social_user")
    @JsonIgnore
    private User user;


    public void setUser(User user) {
        this.user = user;
        user.setSocialProfile(this);
    }

    private String description;
}
