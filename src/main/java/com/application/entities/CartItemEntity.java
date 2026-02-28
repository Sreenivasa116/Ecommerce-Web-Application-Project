package com.application.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Entity

@Table(name = "ecom_cart_items",

        indexes = {
            @Index(name = "idx_cart_id", columnList = "cart_id"),
            @Index(name = "idx_product_id", columnList = "product_id")
        },
        uniqueConstraints = {
            @UniqueConstraint(
                    name = "uk_cart_product",
                    columnNames = {"cart_id", "product_id"}
            )
        }
)

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "cart_item_id")
    private Integer id;

    @Column(name="product_name",nullable = false,length=100)
    private String productName;

    @Column(name = "price",precision = 19,scale = 2,nullable = false)
    private BigDecimal price;

    @Column(name = "cart_item_quantity",nullable = false)
    private Integer quantity;

    // relations
    // Many to one cart items to cart
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id",nullable = false)
    private CartEntity cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id",nullable = false)
    private ProductEntity product;
}
