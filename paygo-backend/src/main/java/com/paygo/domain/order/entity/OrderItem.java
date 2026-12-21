package com.paygo.domain.order.entity;

import com.paygo.domain.product.entity.IconName;
import com.paygo.domain.product.entity.Product;
import com.paygo.domain.product.entity.ProductSize;
import com.paygo.global.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "order_items",
        uniqueConstraints = @UniqueConstraint( columnNames = { "id", "order_id", "product_id" })
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderItem extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Long size;

    @Column(nullable = false, length = 20)
    private String color;

    @Column(nullable = false)
    private Long price; // 개당 할인된 금액 스냅샷

    @Column(nullable = false)
    private Long count;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IconName iconName;

    @Column(nullable = false, length = 20)
    private String itemBg;

    @Column(nullable = false, length = 30)
    private String itemText;

}
