# Nhật ký AI 05: GitHub Actions và artifact

## 1. Ngữ cảnh và mục tiêu

- Ngày ghi nhận: 05/12/2026.
- Tệp: `.github/workflows/test.yml`.
- Mục tiêu: xác nhận workflow build, triển khai Tomcat, chạy kiểm thử headless và lưu artifact.

## 2. Prompt đã gửi cho AI

> “Đối chiếu repo với checklist 6 tuần, rồi hoàn thiện các phần còn thiếu trực tiếp trong bản bài của bạn.”

## 3. Kết quả AI sinh ra

- Workflow chạy trên `ubuntu-latest`, cài JDK 25, build `ROOT.war`, tải Tomcat 10.1.34, khởi động ứng dụng rồi chạy `mvnw verify` với `-Dui.required=true`, `-Dbase.url` và `-Dheadless=true`.
- Bước upload dùng `if: always()` và đưa WAR, Surefire reports, screenshots cùng log Tomcat vào artifact.
- Workflow chưa tạo SQL Server hoặc cấp tài khoản admin; test phụ thuộc DB được Skip theo điều kiện code hiện tại.

## 4. Kiểm tra và chỉnh sửa

- Đã đọc YAML workflow và đối chiếu cách chạy với `BaseTest`/`TEST_PLAN.md`.
- Không tuyên bố Actions đã xanh: lượt này chưa push commit và chưa có run mới trên GitHub.
- Chủ repo cần push thay đổi và kiểm tra run/artifact trên GitHub; không đưa mật khẩu production vào workflow.

## 5. Kết luận

Workflow có đường build/test/artifact, nhưng trạng thái xanh phải được xác nhận bằng một lần chạy thật trên GitHub.
