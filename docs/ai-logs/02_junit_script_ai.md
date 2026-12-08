# Nhật ký AI 02: JUnit 5 cho Controller

## 1. Ngữ cảnh và mục tiêu

- Ngày ghi nhận: 02/12/2026.
- Mã nguồn: `src/test/java/com/poly/sof309/controllers/` và `AppConfigTest`.
- Mục tiêu: kiểm tra kỹ thuật JUnit, biên đầu vào, ngoại lệ và mức cô lập khỏi SQL Server.

## 2. Prompt đã gửi cho AI

> “Đối chiếu repo với checklist 6 tuần, rồi hoàn thiện các phần còn thiếu trực tiếp trong bản bài của bạn.”

## 3. Kết quả AI sinh ra

- `ChiTietGioHangControllerTest`, `KhachHangControllerTest`, `LoginControllerTest` và `RegisterControllerTest` dùng mock cho request/response và DAO.
- Các lớp có nhiều `@ParameterizedTest`/`@CsvSource` để kiểm tra dữ liệu thiếu, sai kiểu, giá trị biên và hành vi theo vai trò.
- Các test dùng `assertThrows` cho một số lỗi servlet/encoding/DAO.
- ZIP đính kèm có báo cáo Surefire cũ ghi lần lượt 4, 47, 42, 45 và 24 test với 0 failure/0 error. Đây là số liệu artifact cũ, không phải lượt chạy hiện tại.

## 4. Kiểm tra và chỉnh sửa

- Đã tìm trong test source và xác nhận các kỹ thuật JUnit nêu trên có mặt.
- Lệnh lượt này: `./mvnw.cmd --batch-mode clean test`.
- Kết quả chạy mới được ghi trong `docs/TEST_RESULTS.md`; lần chạy không hoàn tất nên không lấy số liệu cũ làm kết quả mới.
- Mock DAO kiểm tra logic controller, không xác minh schema/transaction thật trên SQL Server.

## 5. Kết luận

AI hỗ trợ kiểm tra kỹ thuật và ghi lại giới hạn của unit test. Không nhận các test source đã có là code do lượt AI này tạo.
