# Nhật ký AI 03: Selenium Page Object và TestNG

## 1. Ngữ cảnh và mục tiêu

- Ngày ghi nhận: 08/12/2026.
- Mã nguồn: `src/test/java/com/poly/sof309/ui/pages/`, `ui/tests/`, `ui/listeners/` và `testng.xml`.
- Mục tiêu: rà soát POM, explicit wait, TestNG groups, DataProvider và ảnh khi test lỗi.

## 2. Prompt đã gửi cho AI

> “Soát kỹ cấu hình và các bài test trước khi sửa, chạy bộ test hiện có, rồi chuẩn bị slide và gói nộp sạch.”

## 3. Kết quả AI sinh ra

- `LoginPage`, `RegisterPage` và `CrudPage` kế thừa `BasePage`; locator và tương tác nằm trong Page Object.
- `BasePage` dùng `WebDriverWait`/`ExpectedConditions`; không tìm thấy `Thread.sleep()` trong test source.
- `LoginTest` và `RegisterTest` có nhóm `smoke`/`regression`, DataProvider và một số phụ thuộc phương thức.
- `CrudTest` phụ thuộc chuỗi thêm → đọc/sửa/xóa khách hàng để dọn dữ liệu.
- `ScreenshotListener` lưu PNG vào `screenshots/` khi test thất bại và lấy WebDriver từ `BaseTest`.

## 4. Kiểm tra và chỉnh sửa

- Đã tìm trực tiếp annotation và tên lớp; suite có listener và nhóm smoke/regression.
- Test DB/admin có điều kiện và có thể Skip nếu thiếu cấu hình. Cần đọc Pass/Fail/Skip riêng; Skip không phải Pass.
- Screenshot có sẵn là artifact lịch sử; không chứng minh lần chạy hiện tại tạo ra chúng.

## 5. Kết luận

Khung POM và TestNG đáp ứng kỹ thuật tuần 3–4. Cần web/SQL Server thử nghiệm để xác nhận luồng CRUD cần đăng nhập.
