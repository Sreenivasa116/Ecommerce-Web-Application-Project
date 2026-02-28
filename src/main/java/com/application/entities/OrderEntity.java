package com.application.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ecom_orders",
        indexes = {
                @Index(name = "idx_order_user", columnList = "user_id")
        }
        )
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"orderItems"})
@EqualsAndHashCode(exclude = {"orderItems"})
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orders_id")
    private Integer id;

    @Column(name = "ordered_date_time",nullable = false,updatable = false)
    private LocalDateTime orderDate;

    @Column(name = "order_updated_at")
    private LocalDateTime orderUpdatedAt;

    @Column(name = "order_total_amount",precision = 19,scale = 2,nullable= false)
    private BigDecimal totalAmount;

    @Column(name = "status",nullable = false,length = 20)
    private String status;

    @Column(name= "version",nullable = false)
    @Version
    private long version;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id",nullable = false)
    private UserEntity user;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL,fetch = FetchType.LAZY, orphanRemoval = true)
    private List<OrderItemEntity> orderItems=new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.orderDate = LocalDateTime.now();
        this.orderUpdatedAt = this.orderDate;
    }
    @PreUpdate
    protected void onUpdate(){
        this.orderUpdatedAt = LocalDateTime.now();
    }

}
