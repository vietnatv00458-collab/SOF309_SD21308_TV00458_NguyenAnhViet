# Nhật ký AI 01: Đặc tả và thiết kế kiểm thử

## 1. Ngữ cảnh và mục tiêu

- Dự án: QuanLyCafe, Java 25, Jakarta Servlet/JSP, SQL Server.
- Ngày ghi nhận lượt rà soát này: 01/12/2026.
- Mục tiêu: đối chiếu đặc tả, Test Plan, Test Case và unit test đã có với mã nguồn thực tế.
- Nguồn rà soát: `docs/SPECIFICATIONS.md`, `docs/TEST_PLAN.md`, `docs/TEST_CASES.md` và bốn lớp controller test.

## 2. Prompt đã gửi cho AI

> “Mình cần bạn hướng dẫn cho mình làm đủ 6 tuần (1-6) trong link này để mình hoàn thành được file bài của mình”

Đây là yêu cầu cho lượt hoàn thiện hiện tại. Bản nháp log trước trong repo nhắc tới phiên Claude cũ nhưng không kèm hội thoại gốc; nhật ký này không xem trao đổi cũ là đã xác minh.

## 3. Kết quả AI sinh ra

- Đặc tả mô tả xác thực, khách hàng và chi tiết giỏ hàng theo servlet hiện tại; chức năng chưa có test được ghi là chưa kiểm chứng.
- Test Plan phân biệt unit/controller, UI và integration/E2E.
- Test Case liên kết ca với test tự động; ca chưa chạy không được tự đánh dấu Pass.
- Bốn lớp unit test sử dụng JUnit 5/Mockito, có `@ParameterizedTest`, `@CsvSource` và `assertThrows`.

## 4. Kiểm tra và chỉnh sửa

- Đối chiếu tên file, package, chức năng và test case với repo clone từ GitHub.
- Xác nhận có test cho `LoginServlet`, `RegisterServlet`, `KhachHangServlet`, `ChiTietGioHangServlet` và cấu hình JDBC.
- Chỉ cập nhật trạng thái sau khi có báo cáo Maven mới.
- Không suy diễn test unit với DAO giả là kiểm chứng SQL Server, thanh toán hay email.

## 5. Kết luận

AI hỗ trợ rà soát liên kết giữa đặc tả và test source. Các test đã có trước lượt hỗ trợ này; tác giả cần đọc và chịu trách nhiệm về nghiệp vụ được mô tả.
