# Nhật ký AI 04: Phân tích báo cáo test và điều kiện môi trường

## 1. Ngữ cảnh và mục tiêu

- Ngày ghi nhận: 08/12/2026.
- Mục tiêu: phân biệt lỗi ứng dụng với test bị bỏ qua do môi trường chưa sẵn sàng.

## 2. Prompt đã gửi cho AI

> “Báo cáo build có 162 unit test chạy, không lỗi; báo cáo TestNG lại ghi 36 test bị bỏ qua, nên đây là điểm mình sẽ kiểm tra kỹ hơn…”

Đây là nhận xét ban đầu trong cuộc trao đổi về ZIP đính kèm.

## 3. Kết quả AI sinh ra

- Artifact trong ZIP có các báo cáo JUnit không lỗi và `TestSuite.txt` ghi 36 test bị Skip.
- `BaseTest` kiểm tra `BASE_URL/login`; nếu web chưa chạy thì mặc định ném `SkipException`. Với `-Dui.required=true`, thiếu web sẽ thành lỗi.
- Test cần DB/admin kiểm tra `-Dui.db`, `-Dadmin.user` và `-Dadmin.pass`; workflow hiện không bật các điều kiện này nên các luồng tương ứng chưa được xác nhận.

## 4. Kiểm tra và chỉnh sửa

- Đối chiếu điều kiện Skip trong `BaseTest`, `LoginTest`, `RegisterTest` và `CrudTest`.
- Lượt chạy Maven mới cũng dừng trong `ChiTietGioHangControllerTest`; lần đầu có thông báo pipe attach của Java. Chưa xác nhận mối liên hệ nhân quả.
- Chưa quy kết nguyên nhân chính xác cho 36 Skip trong artifact cũ vì nội dung chi tiết từng ca chưa được xác minh.
- Lượt chạy Maven mới được ghi riêng trong `docs/TEST_RESULTS.md`; không gộp số liệu từ hai lần chạy.

## 5. Kết luận

Số Skip cần được nêu rõ. Để xác minh đăng nhập Admin/CRUD, cần web đã deploy, SQL Server test có schema/dữ liệu và tài khoản quản trị thử nghiệm.
