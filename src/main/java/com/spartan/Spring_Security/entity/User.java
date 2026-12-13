package com.spartan.Spring_Security.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id ;

    @Column(nullable=false,unique=true)
   private String username;


    @Column(nullable=false)
   private String password;


  private boolean enabled=true;


  @ManyToMany
  @JoinTable(name="user_roles",
  joinColumns = @JoinColumn(name="user_id"),
  inverseJoinColumns=@JoinColumn(name="role_id"))

  @Column(nullable = false)
  private Set<Role> roles = new HashSet<>();


}
