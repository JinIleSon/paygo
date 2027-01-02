# Paygo — 지갑 충전부터 정산까지, 결제 커머스 플랫폼

![Status](https://img.shields.io/badge/상태-진행중-yellow)
![Frontend](https://img.shields.io/badge/Frontend-완료-brightgreen)
![Backend](https://img.shields.io/badge/Backend-개발중-yellow)
![Concurrency](https://img.shields.io/badge/동시성_제어-낙관적_락_구현중-yellow)

## 프로젝트 소개
지갑 충전 → 상품 구매 → 판매자 정산까지, 돈의 흐름 전체를 
설계한 결제 커머스 플랫폼입니다.

## 스크린샷

<br><br>
상품 목록
<br><br>
<img width="1262" height="1336" alt="image" src="https://github.com/user-attachments/assets/201acfdb-e0f9-4c5f-9968-1682723cd709" />

<br><br>
상품 상세
<br><br>
<img width="1288" height="1080" alt="image" src="https://github.com/user-attachments/assets/9c931c74-1b83-4307-bbbd-8cfa690fa406" />

<br><br>
장바구니
<br><br>
<img width="1261" height="1120" alt="image" src="https://github.com/user-attachments/assets/8deddbf3-e213-4018-81e6-beec13e4aa33" />

<br><br>
주문/결제
<br><br>
<img width="1260" height="1288" alt="image" src="https://github.com/user-attachments/assets/8a6e7f4b-1ca3-4ecb-a90f-401de9de0453" />

<br><br>
주문 내역
<br><br>
<img width="1267" height="1722" alt="Group 4" src="https://github.com/user-attachments/assets/cb7a22c0-63bb-40d9-b8e7-b081915f5fc5" />

<br><br>
주문 상세
<br><br>
<img width="1276" height="901" alt="image" src="https://github.com/user-attachments/assets/b3af3a44-90df-4966-a96b-46bbb873bf11" />

<br><br>
지갑 홈
<br><br>
<img width="1285" height="1050" alt="image" src="https://github.com/user-attachments/assets/a8e1f2e6-085b-4b38-bc8d-1f8bf71a7f38" />

<br><br>
충전
<br><br>
<img width="1287" height="1018" alt="image" src="https://github.com/user-attachments/assets/dce58e22-209c-40c8-abd0-86bbdf1a981c" />

<br><br>
거래내역
<br><br>
<img width="1274" height="970" alt="image" src="https://github.com/user-attachments/assets/ceac7558-1046-4b42-b67e-f9c2d7598638" />

<br><br>
로그인
<br><br>
<img width="1278" height="928" alt="image" src="https://github.com/user-attachments/assets/9aa993fb-52b0-468f-935c-61b0db2f504f" />

<br><br>
회원가입
<br><br>
<img width="1271" height="1052" alt="image" src="https://github.com/user-attachments/assets/3e85bca0-ef15-4f63-a834-de0f7ac4d660" />

<br><br>
서비스 이용약관
<br><br>
<img width="1210" height="1025" alt="image" src="https://github.com/user-attachments/assets/69a76546-2bec-4eb0-8ef0-2c21e5b79204" />

## 기술 스택
| 구분 | 상태 | 내용 |
|---|---|---|
| Frontend | ✅ 화면 구현 완료 | React, TypeScript, Tailwind, React Query, Zustand |
| Backend | 🔧 개발 중 | Java 21, Spring Boot, Spring Data JPA, Spring Security (예정: QueryDSL, Redisson) |
| DB | ✅ Entity 구현 완료 | MySQL 8.0, Redis 7 |
| Infra | 🔧 로컬 환경 구성 | Docker Compose (예정: GitHub Actions, Railway) |

## 아키텍처 설계
이 프로젝트의 핵심은 화면 UX 자체가 아니라 그 아래 깔린 
동시성/트랜잭션 설계입니다.

- **지갑 잔액 (구현 중)**: 낙관적 락(`@Version`)으로 동시 변경을 감지하고, 
  충돌하면 409 응답으로 재시도를 안내
- **상품 재고 (예정)**: Redis 분산 락(Redisson)으로 차감
  → 화면에서도 재고 1개 남은 상품에 경고 문구를 미리 노출해 
    이 시나리오를 UX로 먼저 검증
- **트랜잭션 (예정)**: 주문→결제→재고차감→정산을 하나의 
  트랜잭션으로 묶고, 실패 시 전체 롤백 + 실패 내역 별도 보존
  → 주문내역 화면의 "결제실패, 잔액 차감 안 됨" 문구가 
    이 설계를 미리 반영한 것

## 진행 상황
> 마지막 업데이트: 2027-01-03 · 현재 작업: 지갑 낙관적 락 구현

### 1단계: 프론트엔드
- [x] 화면 설계 및 구현 (12개 / 12개)

### 2단계: 백엔드 환경 구성
- [x] Spring Boot 프로젝트 구성 (도메인 기준 패키지 구조)
- [x] Docker Compose 로컬 개발 환경 (MySQL 8.0, Redis 7)

### 3단계: DB 설계 · Entity 구현
- [x] 회원 · 지갑 · 계좌
- [x] 상품 (1:N 사이즈 · 색상 분리)
- [x] 쿠폰 · 공지
- [x] 주문 · 주문 항목 (결제 시점 가격 · 옵션 스냅샷)
- [x] 거래내역 · 정산

### 4단계: 백엔드 API
- [x] 공통 예외 처리 (에러 코드 · 응답 형식 통일)
- [ ] 회원 (회원가입 · 로그인, JWT)
- [ ] 지갑 (충전 · 잔액 조회)
- [ ] 상품 (목록 · 상세)
- [ ] 주문 · 결제
- [ ] 정산

### 5단계: 동시성 제어
- [ ] 지갑 잔액: 낙관적 락 (`@Version`) — 진행 중
  - [x] 지갑 Entity에 `@Version` 적용
  - [x] 충돌 시 409 응답 처리
  - [ ] 충전 · 차감 로직에 연결
- [ ] 상품 재고 차감: Redis 분산 락
- [ ] 주문 시 지갑 · 재고 · 정산 트랜잭션 원자성 보장
- [ ] 동시성 테스트
