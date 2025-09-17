package com.social.post.is.little.blog.model;

import jakarta.persistence.*;

@Entity
@Table(name = "userPost")
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name =  "id_user")
    private Integer id;

    @Column
    private String username;

    @Column
    private String password;

    @Column
    private String email;

    @Column
    private String firstName;
}
