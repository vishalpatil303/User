package com.user.model;

import com.user.model.base.UserAuditable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@Table(name = "users")
public class User extends UserAuditable{

	@SequenceGenerator(name = "user_sequence", sequenceName = "user_sequence", allocationSize = 1)

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_sequence")
    private Long id;
    @NotEmpty(message = "First Name Can not be Empty.")
    private String firstName;
    @NotEmpty(message = "Last Name Can not be Empty.")
    private String lastName;
    @Email(message = "Enter valid Email")
    @Column(unique = true)
    private String email;
    private String password;
    private String address;
    private String phone;
    private boolean enabled = false;
    private String title;
    private String bio;
    private String profileImageUrl;
    private boolean isAccountVerified;
    private boolean nonLocked;
    private boolean isUsing2FA;

}
