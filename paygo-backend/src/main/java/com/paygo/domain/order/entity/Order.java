package com.paygo.domain.order.entity;

import com.paygo.domain.coupon.entity.Coupon;
import com.paygo.domain.user.entity.User;
import com.paygo.global.common.enums.PaymentMethod;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coupon_id", unique = true)
    private Coupon coupon;

    @Column(nullable = false)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private Long discount; // 할인된 금액

    @Column(nullable = false)
    private Long totalPrice; // "할인까지 적용된" 총 금액 - 사용자 개인이 사용한 쿠폰까지 적용된 금액 저장

    private String failureReason; // 실패 사유 - 결제실패 시 존재

    private Long refundAmount; // 환불 시 존재

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Column(nullable = false)
    private String recipient;

    @Column(nullable = false)
    private String recipientAddress;

    @Column(nullable = false, length = 20)
    private String recipientPhone;

    // cancelled, paymentFailed일 때 carrier, trackingNumber이 없음
    private String carrier; // 택배사

    @Column(length = 40)
    private String trackingNumber; // 운송장 번호 - 앞이 0이 오는 경우가 있어 string

    // paymentFailed일 때 transactionNumber가 없음
    @Column(length = 40)
    private String transactionNumber; // 사용자에게 보이는 거래번호

}
