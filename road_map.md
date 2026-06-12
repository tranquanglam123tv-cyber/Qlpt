# Rental Management System (RMS)

## Smart Rental Room Management Platform

Version: 1.0

---

# 1. Project Overview

## 1.1 Project Name

## Rental Management System (RMS) 

---

## 1.2 Project Description

Rental Management System là hệ thống hỗ trợ chủ nhà trọ quản lý toàn bộ hoạt động cho thuê phòng trên một nền tảng duy nhất.

Hệ thống giúp:

- Quản lý khu trọ
- Quản lý phòng
- Quản lý người thuê
- Quản lý hợp đồng
- Theo dõi điện nước
- Tạo hóa đơn tự động
- Quản lý thanh toán
- Theo dõi doanh thu
- Xuất hóa đơn PDF

Mục tiêu:

- Giảm sai sót trong quản lý
- Tự động hóa quy trình tính tiền
- Tiết kiệm thời gian cho chủ trọ
- Dễ dàng mở rộng trong tương lai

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

## Mobile Application

- Flutter
- Dart

---

## Database

- MySQL 8

---

## API Testing

- Postman

---

## Version Control

- GitHub

---

## PDF Generation

- OpenPDF hoặc iText PDF

---

# 3. User Roles

## Landlord (Chủ Trọ)

Quản lý toàn bộ hệ thống:

- Quản lý khu trọ
- Quản lý phòng
- Quản lý người thuê
- Quản lý hợp đồng
- Quản lý điện nước
- Quản lý hóa đơn
- Quản lý thanh toán
- Xem báo cáo

---

# 4. Functional Requirements

---

# Feature 1 - Authentication

## Register

Chủ trọ đăng ký tài khoản

Thông tin:

- Email
- Password
- Full Name
- Phone Number

---

## Login

Đăng nhập bằng:

- Email
- Password

Sử dụng:

- JWT Authentication

---

## Profile

Xem và cập nhật:

- Họ tên
- Số điện thoại
- Email

---

# Feature 2 - Boarding House Management

Quản lý nhiều khu trọ.

## Chức năng

- Thêm khu trọ
- Cập nhật khu trọ
- Xóa khu trọ
- Xem danh sách khu trọ

## Thông tin

- Tên khu trọ
- Địa chỉ
- Mô tả

---

# Feature 3 - Room Management

Quản lý phòng trong từng khu trọ.

## Chức năng

- Thêm phòng
- Sửa phòng
- Xóa phòng
- Xem danh sách phòng

## Thông tin phòng

- Tên phòng
- Giá thuê
- Diện tích
- Tiền cọc
- Số người tối đa

## Trạng thái

- Available
- Occupied
- Maintenance

---

# Feature 4 - Tenant Management

Quản lý người thuê.

## Chức năng

- Thêm người thuê
- Cập nhật thông tin
- Xóa người thuê
- Tìm kiếm người thuê

## Thông tin

- Họ tên
- Số điện thoại
- CCCD
- Ngày sinh
- Địa chỉ

---

# Feature 5 - Contract Management

Quản lý hợp đồng thuê.

## Chức năng

- Tạo hợp đồng
- Gia hạn hợp đồng
- Kết thúc hợp đồng
- Xem lịch sử hợp đồng

## Thông tin

- Người thuê
- Phòng thuê
- Ngày bắt đầu
- Ngày kết thúc
- Tiền cọc
- Giá thuê

## Trạng thái

- Active
- Expired
- Terminated

---

# Feature 6 - Meter Reading Management

Quản lý điện nước hàng tháng.

## Chức năng

- Nhập chỉ số điện
- Nhập chỉ số nước
- Lưu lịch sử

## Thông tin

### Điện

- Chỉ số cũ
- Chỉ số mới
- Đơn giá

### Nước

- Chỉ số cũ
- Chỉ số mới
- Đơn giá

---

# Feature 7 - Invoice Management

Tự động tạo hóa đơn hàng tháng.

## Chức năng

- Tạo hóa đơn
- Xem hóa đơn
- Cập nhật hóa đơn

## Thành phần hóa đơn

- Tiền phòng
- Tiền điện
- Tiền nước
- Phí dịch vụ khác

## Trạng thái

- Paid
- Unpaid

---

# Feature 8 - Payment Management

Quản lý thanh toán.

## Chức năng

- Xác nhận thanh toán
- Lưu lịch sử thanh toán

## Thông tin

- Số tiền
- Ngày thanh toán
- Ghi chú

---

# Feature 9 - Notification Management

Thông báo trong hệ thống.

## Chức năng

- Thông báo hóa đơn mới
- Thông báo chưa thanh toán
- Thông báo hợp đồng sắp hết hạn

## Trạng thái

- Read
- Unread

---

# Feature 10 - Dashboard

Tổng quan hệ thống.

## Thống kê

- Tổng số phòng
- Số phòng đang thuê
- Số phòng trống
- Tổng doanh thu
- Hóa đơn chưa thanh toán
- Hợp đồng sắp hết hạn

---

# Feature 11 - PDF Export

Xuất hóa đơn PDF.

## Chức năng

- Xuất hóa đơn PDF
- Tải về thiết bị

---

# 5. Non-Functional Requirements

## Performance

- API Response < 2 giây

---

## Security

- JWT Authentication
- Password Hashing
- HTTPS

---

## Reliability

- Hệ thống hoạt động ổn định

---

## Scalability

- Có khả năng mở rộng trong tương lai

---

# 6. Database Design

## User

- id
- email
- password
- full_name
- phone

---

## BoardingHouse

- id
- name
- address
- description
- owner_id

---

## Room

- id
- boarding_house_id
- room_name
- rent_price
- deposit
- area
- max_people
- status

---

## Tenant

- id
- full_name
- phone
- cccd
- birth_date
- address

---

## Contract

- id
- room_id
- tenant_id
- start_date
- end_date
- deposit
- rent_price
- status

---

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

---

## Invoice

- id

- room_id

- month

- rent_cost

- electricity_cost

- water_cost

- other_cost

- total_amount

- status

---

## Payment

- id
- invoice_id
- amount
- payment_date
- note

---

## Notification

- id
- user_id
- title
- content
- is_read

---

# 7. REST API Modules

## Authentication

/api/auth

---

## Boarding House

/api/boarding-houses

---

## Room

/api/rooms

---

## Tenant

/api/tenants

---

## Contract

/api/contracts

---

## Meter Reading

/api/meters

---

## Invoice

/api/invoices

---

## Payment

/api/payments

---

## Notification

/api/notifications

---

## Dashboard

/api/dashboard

---

# 8. Mobile Screens

## Authentication

- Login Screen
- Register Screen

---

## Dashboard

- Dashboard Screen

---

## Boarding House

- Boarding House List
- Create Boarding House

---

## Room

- Room List
- Room Detail
- Create Room

---

## Tenant

- Tenant List
- Tenant Detail

---

## Contract

- Contract List
- Contract Detail

---

## Meter Reading

- Meter Reading List
- Add Meter Reading

---

## Invoice

- Invoice List
- Invoice Detail

---

## Payment

- Payment List

---

## Profile

- User Profile

---

# 9. 70-Day Development Roadmap

## Phase 1 (Day 1 - Day 10)

### Project Foundation

Tasks:

- Setup Spring Boot Project
- Setup MySQL
- Setup Flutter Project
- Setup GitHub
- Setup JWT Authentication

Deliverable:

Authentication Module

---

## Phase 2 (Day 11 - Day 20)

### Boarding House Management

Tasks:

- CRUD Boarding House
- API Testing
- Flutter UI

Deliverable:

Boarding House Module

---

## Phase 3 (Day 21 - Day 30)

### Room Management

Tasks:

- Room CRUD
- Room Status Management
- Flutter UI

Deliverable:

Room Module

---

## Phase 4 (Day 31 - Day 40)

### Tenant + Contract

Tasks:

- Tenant CRUD
- Contract CRUD
- Room Assignment

Deliverable:

Tenant Management

---

## Phase 5 (Day 41 - Day 50)

### Meter Reading

Tasks:

- Electricity Management
- Water Management
- Consumption Calculation

Deliverable:

Meter Reading Module

---

## Phase 6 (Day 51 - Day 58)

### Invoice System

Tasks:

- Invoice Generation
- Invoice Calculation
- Invoice Listing

Deliverable:

Billing Module

---

## Phase 7 (Day 59 - Day 64)

### Payment System

Tasks:

- Payment Tracking
- Payment History
- Invoice Status Update

Deliverable:

Payment Module

---

## Phase 8 (Day 65 - Day 67)

### Dashboard

Tasks:

- Revenue Statistics
- Occupancy Statistics

Deliverable:

Dashboard Module

---

## Phase 9 (Day 68 - Day 70)

### Finalization

Tasks:

- PDF Export
- Bug Fix
- UI Improvement
- Final Testing

Deliverable:

Production MVP

---

# 10. Success Metrics

## Business Metrics

- Giảm thời gian quản lý phòng trọ
- Tự động hóa tính hóa đơn
- Giảm sai sót trong tính tiền

---

## System Metrics

- API Success Rate > 99%
- Response Time < 2s

---

# Conclusion

Rental Management System là hệ thống quản lý phòng trọ giúp:

- Quản lý tập trung
- Tự động tính hóa đơn
- Quản lý thanh toán
- Theo dõi doanh thu

Hệ thống được xây dựng theo kiến trúc Client - Server sử dụng:

- Flutter Mobile Application
- Spring Boot REST API
- MySQL Database

và có thể mở rộng thành sản phẩm thực tế trong tương lai.

Lưu ý: Sau khi đọc xong dự án này bạn đừng sửa trực tiếp code mà hãy cung cấp đầy đủ, chi tiết code mẫu để tôi code theo, mục tiêu là để tôi học hỏi từ từ theo thời gian, chứ không phải là copy mù quáng.
