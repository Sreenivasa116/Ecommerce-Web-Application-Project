package com.application.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"cart", "order"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Table(name= "ecom_users",

        indexes = {
                @Index(name = "idx_user_email", columnList = "email"),
                @Index(name = "idx_user_username", columnList = "username"),
                @Index(name = "idx_user_phone", columnList = "phone_number")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_email", columnNames = "email")
        }
)
public class UserEntity {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "users_id")
    private Integer id;

    @Column(name = "username",nullable = false,length = 100)
    private String name;
    @Column(name = "userpassword",nullable = false)
    private String password;

    @Column(name="role",nullable = false,length = 8)
    private String role;
    @Column(name = "email",nullable = false, unique = true,length = 150)
    private String email;
    @Column(name = "phone_number",nullable = false,length=20)
    private String phoneNumber;
    @Column(name = "address",nullable = false,length = 500)
    private String address;


    @Column(name = "created_date",nullable = false,updatable = false)
    private LocalDateTime createdDate;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate(){
        this.createdDate = LocalDateTime.now();
        this.updatedAt = this.createdDate;
    }
    @PreUpdate
    protected void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }
// User Cart One to One
    @OneToOne(mappedBy = "user",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,orphanRemoval = true)
    private CartEntity cart;

//  User Order One to Many
    @OneToMany(mappedBy = "user",cascade = {CascadeType.PERSIST,
            CascadeType.MERGE},fetch = FetchType.LAZY)
    private List<OrderEntity> orders = new ArrayList<>();

}
