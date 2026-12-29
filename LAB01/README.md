# 🧪 LAB KIỂM THỬ PHẦN MỀM

## 📌 Thông tin sinh viên

- **Họ và tên:** Đoàn Ngọc Phương Thanh
- **Lớp:** 12_ĐH_CNPM2
- **Môn học:** Kiểm thử phần mềm

## 📖 Giới thiệu

Repository lưu trữ các bài thực hành môn Kiểm thử phần mềm,
bao gồm mã nguồn, các trường hợp kiểm thử và kết quả thực thi.

## 🛠️ Công nghệ sử dụng

- Java JDK 23
- Apache NetBeans IDE 25
- Apache Maven
- JUnit Jupiter 6.1.1

## 📂 Danh sách bài thực hành

| STT | Bài thực hành | Nội dung | Trạng thái |
|-----|---------------|----------|------------|
| 01 | [Lab 01](./Lab01) | Kiểm thử đơn vị với JUnit | ✅ Hoàn thành |

## 📝 Lab 01 - Kiểm thử đơn vị với JUnit

### 1. Lab01_JUnit

- Cấu hình thư viện JUnit.
- Kiểm tra hai chuỗi bằng assertEquals().
- Kiểm tra số chẵn bằng @ValueSource.
- Kiểm tra số nguyên tố.
- Tìm số lớn nhất trong ba số.

### 2. Lab01_ThucHanh

- TH1: Kiểm thử lớp MayTinh bằng @Test.
- TH2: Kiểm thử nhiều bộ dữ liệu bằng @CsvSource.
- TH3: Kiểm thử lớp ChuoiTienIch.

### 3. Kết quả kiểm thử

| Lớp kiểm thử | Số test PASS |
|--------------|-------------:|
| TestJUnit | 1 |
| AppTest | 2 |
| MathUtilsTest | 15 |
| MayTinhTest | 4 |
| MayTinhCsvTest | 5 |
| ChuoiTienIchTest | 9 |
| **Tổng cộng** | **36** |

## 🚀 Hướng dẫn chạy chương trình

1. Cài đặt JDK và Apache NetBeans.
2. Tải repository về máy.
3. Mở NetBeans và chọn File → Open Project.
4. Mở dự án cần kiểm thử trong thư mục Lab01.
5. Đợi Maven tải các thư viện cần thiết.
6. Nhấn Alt + F6 để chạy toàn bộ kiểm thử.
7. Xem kết quả tại cửa sổ Output.

## 🎯 Mục tiêu học tập

- Nắm vững kiến thức cơ bản về kiểm thử phần mềm.
- Thiết kế và thực thi các test case.
- Sử dụng các công cụ kiểm thử tự động.
- Phân tích kết quả kiểm thử và phát hiện lỗi.
