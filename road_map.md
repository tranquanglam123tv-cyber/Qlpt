# Rental Management System (RMS)

## Smart Rental Property Management Platform

---

# 1. Project Overview

## 1.1 Project Name

**Rental Management System (RMS)**

---

## 1.2 Project Vision

Rental Management System là nền tảng quản lý phòng trọ thông minh giúp chủ nhà trọ quản lý toàn bộ hoạt động kinh doanh trên một hệ thống duy nhất.

Hệ thống hỗ trợ:

- Quản lý nhiều khu trọ
- Quản lý phòng
- Quản lý khách thuê
- Quản lý hợp đồng
- Quản lý điện nước
- Tự động tạo hóa đơn
- Theo dõi thanh toán
- Thống kê doanh thu
- Xuất hóa đơn PDF

Mục tiêu:

- Số hóa quy trình quản lý nhà trọ
- Giảm sai sót khi tính tiền
- Tiết kiệm thời gian vận hành
- Tăng khả năng mở rộng kinh doanh

---

## 1.3 Product Positioning

RMS không chỉ là:

"Ứng dụng ghi chép tiền phòng"

Mà là:

"Nền tảng quản lý tài sản cho thuê (Rental Property Platform)"

Có khả năng phát triển thành:

- SaaS cho chủ nhà trọ
- SaaS cho ký túc xá
- SaaS cho căn hộ mini
- SaaS cho chung cư cho thuê

---

# 2. Technology Stack

## Backend

- Java 17
- Spring Boot 3.x
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- Maven

---

## Mobile

- Flutter
- Dart

---

## Database

- MySQL 8

---

## API Testing

- Postman

---

## PDF Generation

- OpenPDF

---

## Version Control

- GitHub

---

# 3. User Roles

## Landlord

Có thể:

- Quản lý khu trọ
- Quản lý phòng
- Quản lý khách thuê
- Quản lý hợp đồng
- Quản lý điện nước
- Quản lý hóa đơn
- Theo dõi doanh thu
- Quản lý thanh toán

---

## Tenant (Future)

Có thể:

- Xem hóa đơn
- Xem lịch sử thanh toán
- Nhận thông báo
- Thanh toán online

---

# 4. Core Features

## Feature 1 - Authentication

### Register

- Email
- Password
- Full Name
- Phone

### Login

- JWT Authentication

### Forgot Password

- Email OTP (Future)

### Profile

- Update Information
- Change Password

---

## Feature 2 - Boarding House Management

### Description

Một chủ trọ có thể quản lý nhiều khu trọ.

### Functions

- Create Boarding House
- Update Boarding House
- Delete Boarding House
- View Boarding House

### Information

- Name
- Address
- Description

---

## Feature 3 - Room Management

### Functions

- Create Room
- Update Room
- Delete Room
- Search Room

### Room Information

- Room Code
- Room Name
- Rent Price
- Deposit
- Area
- Maximum Occupants

### Room Status

- Available
- Occupied
- Maintenance
- Reserved

### Business Rules

Không thể xóa phòng đang có hợp đồng hiệu lực.

---

## Feature 4 - Tenant Management

### Functions

- Add Tenant
- Update Tenant
- Delete Tenant
- Search Tenant

### Information

- Full Name
- Phone
- CCCD
- Birth Date
- Permanent Address

### Future

- Upload CCCD Image
- Face Verification

---

## Feature 5 - Contract Management

### Functions

- Create Contract
- Renew Contract
- Terminate Contract
- Contract History

### Contract Information

- Room
- Tenant
- Start Date
- End Date
- Deposit
- Rent Price

### Status

- Draft
- Active
- Expired
- Terminated

### Business Rules

Một phòng chỉ được có một hợp đồng Active.

---

## Feature 6 - Utility Management

### Electricity

- Old Reading
- New Reading
- Unit Price

### Water

- Old Reading
- New Reading
- Unit Price

### Calculation

Consumption = New Reading - Old Reading

Lưu lịch sử từng tháng.

---

## Feature 7 - Billing Engine

### Description

Tự động sinh hóa đơn theo tháng.

### Invoice Components

- Room Fee
- Electricity Fee
- Water Fee
- Parking Fee
- Internet Fee
- Service Fee

### Invoice Status

- Draft
- Pending
- Paid
- Overdue

### Automation

Generate Invoice Monthly

---

## Feature 8 - Payment Management

### Functions

- Confirm Payment
- Payment History
- Invoice Settlement

### Payment Methods

MVP:

- Cash
- Bank Transfer

Future:

- VNPay
- MoMo
- ZaloPay

---

## Feature 9 - Notification System

### Types

- New Invoice
- Contract Expiration
- Overdue Invoice
- Payment Confirmation

### Status

- Read
- Unread

---

## Feature 10 - Dashboard & Analytics

### Statistics

- Total Rooms
- Occupied Rooms
- Empty Rooms
- Occupancy Rate
- Monthly Revenue
- Yearly Revenue

### Charts

- Revenue Trend
- Occupancy Trend

---

## Feature 11 - PDF Export

### Functions

- Export Invoice PDF
- Export Revenue Report
- Export Tenant Report

---

## Feature 12 - Audit Log (NEW)

### Description

Theo dõi lịch sử thao tác.

### Log Examples

- Created Room
- Updated Contract
- Deleted Tenant
- Generated Invoice

---

## Feature 13 - Revenue Analytics (NEW)

### Reports

- Monthly Revenue
- Quarterly Revenue
- Yearly Revenue

### KPIs

- Occupancy Rate
- Revenue Growth
- Outstanding Debt

---

## Feature 14 - Room Lifecycle Management (NEW)

### Lifecycle

Available

↓

Reserved

↓

Occupied

↓

Maintenance

↓

Available

---

# 5. Non Functional Requirements

## Performance

API Response < 2 seconds

## Security

- JWT
- BCrypt
- HTTPS

## Reliability

99% uptime

## Scalability

SaaS Ready

---

# 6. Database Design

## User

- id
- email
- password
- full_name
- phone

## BoardingHouse

- id
- owner_id
- name
- address
- description

## Room

- id
- boarding_house_id
- room_code
- room_name
- rent_price
- deposit
- area
- max_people
- status

## Tenant

- id
- full_name
- phone
- cccd
- birth_date
- address

## Contract

- id
- room_id
- tenant_id
- start_date
- end_date
- rent_price
- deposit
- status

## MeterReading

- id

- room_id

- month

- electricity_old

- electricity_new

- electricity_price

- water_old

- water_new

- water_price

## Invoice

- id

- room_id

- contract_id

- month

- room_fee

- electricity_fee

- water_fee

- service_fee

- total_amount

- status

## Payment

- id
- invoice_id
- amount
- payment_method
- payment_date

## Notification

- id
- user_id
- title
- content
- is_read

## AuditLog

- id
- user_id
- action
- entity_type
- entity_id
- created_at

---

# 7. Backend Architecture

## Layered Architecture

Controller

↓

Service

↓

Repository

↓

Database

---

## Package Structure

com.rms

- auth
- user
- boardinghouse
- room
- tenant
- contract
- meter
- invoice
- payment
- notification
- dashboard
- common

---

# 8. REST API Modules

/api/auth

/api/users

/api/boarding-houses

/api/rooms

/api/tenants

/api/contracts

/api/meters

/api/invoices

/api/payments

/api/notifications

/api/dashboard

/api/reports

---

# 9. MVP Scope

## Included

- Authentication
- Boarding House
- Room Management
- Tenant Management
- Contract Management
- Meter Reading
- Invoice Generation
- Payment Tracking
- Dashboard
- PDF Export

## Excluded

- Tenant App
- Online Payment
- SMS Notification
- AI Prediction

---

# 10. Future Enhancements

## Tenant Mobile App

## Online Payment Gateway

## QR Payment

## OCR Meter Reading

## Multi-Landlord SaaS

## Cloud Storage

Lưu trữ:

- Hợp đồng PDF
- CCCD
- Hình ảnh phòng

---

## Maintenance Management

Quản lý yêu cầu sửa chữa phòng.

---

## Booking System

Đặt phòng trực tuyến.

---

## Tenant Rating System

Đánh giá lịch sử thuê của người thuê.

---

## Expense Management

Quản lý:

- Chi phí sửa chữa
- Điện chung
- Nước chung
- Internet

---

## Revenue & Expense Reports

- Theo tháng
- Theo quý
- Theo năm

---

# 11. 70-Day Development Roadmap

## Phase 1 (Day 1-10)

### Foundation

- Setup GitHub
- Setup Spring Boot
- Setup Flutter
- Setup MySQL
- JWT Authentication
- User Profile
- Global Exception Handler
- Response Wrapper
- Logging

Deliverable:

Authentication Module

---

## Phase 2 (Day 11-18)

### Boarding House Module

- CRUD Boarding House
- Validation
- Search API
- Pagination
- Flutter Screens

Deliverable:

Boarding House Management

---

## Phase 3 (Day 19-28)

### Room Module

- CRUD Room
- Room Status
- Search Room
- Filter Room

Deliverable:

Room Management

---

## Phase 4 (Day 29-38)

### Tenant Module

- CRUD Tenant
- Search Tenant
- Tenant History

Deliverable:

Tenant Management

---

## Phase 5 (Day 39-48)

### Contract Module

- Create Contract
- Renew Contract
- Terminate Contract
- Room Assignment

Deliverable:

Contract Management

---

## Phase 6 (Day 49-56)

### Utility Module

- Electricity Reading
- Water Reading
- Monthly Calculation

Deliverable:

Meter Reading System

---

## Phase 7 (Day 57-63)

### Billing Module

- Invoice Generator
- Invoice Calculation
- Invoice Status

Deliverable:

Billing Engine

---

## Phase 8 (Day 64-67)

### Payment Module

- Payment Tracking
- Payment History

Deliverable:

Payment System

---

## Phase 9 (Day 68-70)

### Finalization

- Dashboard
- PDF Export
- Bug Fix
- Testing
- Deployment

Deliverable:

Production MVP

---

# 12. Success Metrics

## Business Metrics

- Giảm 70% thời gian quản lý
- Giảm 90% lỗi tính hóa đơn

## System Metrics

- API Success > 99%
- Response < 2s

---

# Conclusion

Rental Management System là nền tảng quản lý phòng trọ hiện đại giúp:

- Quản lý tập trung nhiều khu trọ
- Tự động hóa quy trình tính tiền
- Theo dõi điện nước
- Quản lý hợp đồng
- Quản lý thanh toán
- Phân tích doanh thu
- Xuất báo cáo và hóa đơn PDF

Hệ thống được xây dựng theo kiến trúc:

Flutter Mobile Application

↓

Spring Boot REST API

↓

MySQL Database

Rental Management System hướng tới mục tiêu trở thành nền tảng quản lý cho thuê chuyên nghiệp có thể triển khai thực tế cho:

- Nhà trọ
- Ký túc xá
- Căn hộ mini
- Chung cư cho thuê

và có khả năng phát triển thành mô hình SaaS trong tương lai.
Lưu ý: Sau khi đọc xong dự án này bạn đừng sửa trực tiếp code mà hãy cung cấp đầy đủ, chi tiết code mẫu để tôi code theo, mục tiêu là để tôi học hỏi từ từ theo thời gian, chứ không phải là copy mù quáng.
