# Nhật ký AI 06: Rà soát mã nguồn kiểm thử

## 1. Ngữ cảnh và mục tiêu

- Ngày ghi nhận: 06/12/2026.
- Phạm vi: Page Object, test UI, listener, Maven và CI.
- Mục tiêu: nêu điểm tốt, rủi ro và việc cần hoàn tất trước bảo vệ.

## 2. Prompt đã gửi cho AI

> “Mình cần bạn hướng dẫn cho mình làm đủ 6 tuần (1-6) trong link này để mình hoàn thành được file bài của mình”

## 3. Kết quả AI sinh ra

- Điểm tốt: locator tập trung trong Page Object; chờ bằng `WebDriverWait`; listener tự lưu ảnh; test CRUD có phụ thuộc để giữ thứ tự và dọn dữ liệu.
- Rủi ro: report cũ có UI Skip; CRUD cần SQL Server/tài khoản admin; workflow không bật DB test; chưa xác minh Actions mới.
- Hai resource config SMTP/SePay trong bản nguồn có giá trị đã điền. Để tránh đưa thông tin nhạy cảm vào gói nộp, đã bỏ file thật khỏi bản làm việc, thêm `.properties.example`, hướng dẫn environment và quy tắc `.gitignore`.
- Phạm vi chưa được đảm bảo: phân quyền đầy đủ, thanh toán/webhook, toàn bộ phân hệ quản trị và email.
- Đặc tả, Test Plan và Test Case phân biệt chức năng có test với khoảng trống; giữ cách ghi này để không phóng đại độ bao phủ.

## 4. Kiểm tra và chỉnh sửa

- Review dựa trên source và cấu hình trong repo; không thay đổi hành vi ứng dụng trong lượt rà soát này.
- Mã nguồn cấu hình sẵn có đọc environment/system properties; các secret thật không được sao chép sang gói đầu ra.
- Đã thống kê annotation TestNG/JUnit và so sánh với danh sách file trong checklist sáu tuần.
- Kết quả chạy mới được ghi riêng trong `docs/TEST_RESULTS.md`; không sửa log cũ thành “Pass” khi thiếu bằng chứng.

## 5. Kết luận

AI đưa ra nhận xét và giới hạn cần nêu khi bảo vệ. Tác giả cần đọc lại nhận xét, kiểm tra môi trường thật và xác nhận nội dung nộp cuối cùng.
