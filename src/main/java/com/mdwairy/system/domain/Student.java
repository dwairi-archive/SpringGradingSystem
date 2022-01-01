package com.mdwairy.system.domain;

import com.mdwairy.system.user.UserRole;
import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Set;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @NotEmpty
    @Size(min = 2, max = 20, message = "Invalid student number")
    private String number;

    @NotNull
    @NotEmpty
    @Size(min = 2, max = 20, message = "Invalid student firstname")
    private String firstname;

    @NotNull
    @NotEmpty
    @Size(min = 2, max = 20, message = "Invalid student lastname")
    private String lastname;

    @Email(message = "Invalid email address")
    @Column(unique = true, nullable = false)
    private String email;

    @NotNull
    @NotEmpty
    @Size(min = 5, message = "Password must be at least 5 characters")
    private String password;

    private String major;

    private Integer level;

    @Lob
    private String pictureLink;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @OneToMany(mappedBy = "student")
    private Set<CourseRegistration> registeredCourses;

}
