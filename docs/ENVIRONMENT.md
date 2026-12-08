# Cấu hình môi trường local

Không commit mật khẩu SMTP, khóa SePay, mật khẩu cơ sở dữ liệu hoặc tài khoản quản trị.
Các lớp cấu hình đọc system properties/environment variables; hai file `.properties.example`
chỉ là mẫu tên trường.

## Cơ sở dữ liệu

Ứng dụng cần SQL Server và schema `QuanLyCafe`. Có thể cấu hình bằng environment variables:

```powershell
$env:DB_HOST = "localhost"
$env:DB_PORT = "1433"
$env:DB_NAME = "QuanLyCafe"
$env:DB_USERNAME = "<tai-khoan-test>"
$env:DB_PASSWORD = "<mat-khau-test>"
$env:DB_TRUST_SERVER_CERTIFICATE = "true"
```

Không dùng tài khoản production. Nếu cần, đặt `DB_JDBC_URL` thay cho host/port/name.

## SMTP

Đặt `MAIL_SMTP_HOST`, `MAIL_SMTP_PORT`, `MAIL_SMTP_STARTTLS`, `MAIL_SMTP_SSL`,
`MAIL_SMTP_USERNAME`, `MAIL_SMTP_PASSWORD`, `MAIL_FROM_ADDRESS` và `MAIL_FROM_NAME`.
Có thể sao chép `src/main/resources/email.properties.example` thành `email.properties`
cho máy local; file thật đã được thêm vào `.gitignore`.

## SePay

Đặt `SEPAY_API_KEY` (hoặc `SEPAY_WEBHOOK_API_KEY`) và `SEPAY_WEBHOOK_SECRET`
(hoặc `SEPAY_IPN_SECRET`). Các thông tin tài khoản ngân hàng có thể dùng
`SEPAY_BANK_NAME`, `SEPAY_BANK_CODE`, `SEPAY_ACCOUNT_NUMBER`, `SEPAY_ACCOUNT_NAME`
và `SEPAY_PAYMENT_NOTE`.

Không có kết nối SMTP/SePay thật nào được dùng trong unit test hoặc trong lần build hiện tại.
