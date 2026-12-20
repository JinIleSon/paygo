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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_name", nullable = false)
    private Product productName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "size",  nullable = false)
    private ProductSize size;

    @Column(nullable = false, length = 20)
    private String color;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "price",  nullable = false)
    private Product price; // 개당 할인된 금액 스냅샷

    @Column(nullable = false)
    private Long count;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IconName iconName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_bg", nullable = false)
    private Product itemBg;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_text", nullable = false)
    private Product itemText;

}
