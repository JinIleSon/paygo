package com.paygo.domain.order.entity;

import com.paygo.domain.product.entity.Product;
import com.paygo.global.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "items",
        uniqueConstraints = @UniqueConstraint( columnNames = { "id", "order_id", "product_id" })
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Items extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_name", nullable = false)
    private Product productName;

    private Long size;

    @Column(nullable = false, length = 20)
    private String color;

    @Column(nullable = false)
    private Long price;
}
