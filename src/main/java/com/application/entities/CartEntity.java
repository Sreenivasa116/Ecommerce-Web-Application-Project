package com.application.entities;

import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ecom_cart")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"cartItems"})
@EqualsAndHashCode(exclude = {"cartItems"})
public class CartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="cart_id")
    private Integer id;

    @Column(name = "created_at",nullable = false,updatable = false)
    private LocalDateTime createdAt;

    //User and cart one to one

    @OneToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "user_id",nullable = false,unique = true)
    private UserEntity user;

    //DB relation cart to cart item One to Many

    @OneToMany(mappedBy="cart",  cascade = CascadeType.ALL,
            orphanRemoval = true,fetch = FetchType.LAZY)
    private List<CartItemEntity> cartItems = new ArrayList<>() ;

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }

    public void addCartItem(CartItemEntity item){
        cartItems.add(item);
        item.setCart(this);
    }
    public void removeCartItem(CartItemEntity item){
        cartItems.remove(item);
        item.setCart(null);
    }

}
