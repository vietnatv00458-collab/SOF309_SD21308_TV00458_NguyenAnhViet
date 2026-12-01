# Minh chứng sử dụng AI trong kiểm thử

Thư mục này lưu nhật ký tương tác AI dành cho yêu cầu Y6 của môn
**SOF309 - Kiểm thử nâng cao cùng AI**. Mỗi nhật ký là bằng chứng cho quá trình
sử dụng công cụ AI để hỗ trợ thiết kế, lập trình, chạy và rà soát kiểm thử.

## Danh sách hồ sơ bắt buộc

| File | Nội dung chính | Giai đoạn |
|---|---|---|
| `01_test_design_ai.md` | Prompt và kết quả sinh Test Plan/Test Case bằng AI/RAG | Tuần 2 |
| `02_junit_script_ai.md` | Hỗ trợ AI viết JUnit test cho Controller | Tuần 2 |
| `03_selenium_pom_ai.md` | Hỗ trợ AI xây dựng Selenium Page Object Model | Tuần 3-4 |
| `04_debug_logs_ai.md` | Gửi stack trace/lỗi cho AI để phân tích và sửa | Tuần 5 |
| `05_github_actions_ai.md` | Hỗ trợ AI cấu hình GitHub Actions CI/CD | Tuần 5 |
| `06_code_review_ai.md` | AI rà soát và đề xuất tối ưu mã nguồn test | Tuần 6 |

Không gian các file này không phải để trình bày toàn bộ hội thoại. Chỉ giữ lại
prompt có giá trị, kết quả AI liên quan và phần sinh viên đã kiểm chứng hoặc
chỉnh sửa.

## Cấu trúc một nhật ký

Dùng cấu trúc sau cho từng file:

```markdown
# Nhật ký AI: [Tên nội dung]

## 1. Ngữ cảnh và mục tiêu
- Chức năng hoặc file đang làm.
- Kết quả mong muốn.
- Phiên bản công cụ, nếu cần.

## 2. Prompt đã gửi cho AI
> Dán nguyên văn prompt hoặc phần prompt ngắn gọn, đầy đủ ngữ cảnh.

## 3. Kết quả AI sinh ra
Dán kết quả đầu ra đáng lưu giữ. Có thể rút gọn phần lặp lại nhưng không thay
đổi ý nghĩa của kết quả gốc.

## 4. Kiểm tra và chỉnh sửa
- Điều AI làm đúng.
- Điều AI làm sai, thiếu hoặc không phù hợp dự án.
- Mã nguồn/tài liệu đã chỉnh sau khi kiểm tra.
- Lệnh đã chạy và kết quả thực tế.

## 5. Kết luận
Tóm tắt giá trị AI mang lại và xác nhận phần công việc do sinh viên hoàn thiện,
kiểm thử và chịu trách nhiệm.
```

## Yêu cầu khi ghi minh chứng

1. Ghi rõ tài liệu, mã nguồn, chức năng hoặc lớp test làm việc.
2. Không nộp prompt chung chung như: “Hãy viết test cho tôi”.
3. Ghi đủ ngữ cảnh cần thiết để AI hiểu dự án.
4. So sánh kết quả AI với đặc tả và mã nguồn thực tế.
5. Chạy lại code hoặc lệnh đã chỉnh sửa trước khi ghi kết quả.
6. Ghi cả trường hợp thất bại, nguyên nhân và cách khắc phục.
7. Không sao chép nội dung do AI sinh ra mà không hiểu và không kiểm chứng.
8. Không lưu mật khẩu, khóa API, token, thông tin cá nhân hoặc dữ liệu bảo mật.
9. Trình bày trung thực vai trò của AI; AI chỉ hỗ trợ, sinh viên chịu trách nhiệm
   về nội dung cuối cùng.

## Ví dụ ghi kết quả kiểm thử

```text
Lệnh: .\mvnw.cmd --batch-mode clean test
Java: JDK 25
Kết quả trước chỉnh sửa: 3 test lỗi
Nguyên nhân: Selector Selenium phụ thuộc text giao diện cũ
Chỉnh sửa: Thay bằng ID ổn định và thêm WebDriverWait
Kết quả sau chỉnh sửa: 8/8 test pass
```

## Quy trình đề xuất

1. Chọn công cụ AI và xác định phạm vi cần hỗ trợ.
2. Chuẩn bị ngữ cảnh từ `SPECIFICATIONS.md`, mã nguồn hoặc stack trace.
3. Gửi prompt rõ mục tiêu, ràng buộc và định dạng đầu ra.
4. Lưu prompt và kết quả AI có liên quan.
5. Rà soát theo đặc tả, chạy build/test và phát hiện sai lệch.
6. Chỉnh sửa code hoặc tài liệu.
7. Ghi lại việc đã sửa và kết quả sau cùng.

## Danh mục nhanh

- [Test Plan](../TEST_PLAN.md)
- [Test Case](../TEST_CASES.md)
- [Đặc tả hệ thống](../SPECIFICATIONS.md)
- [Hướng dẫn 6 tuần](../HUONG_DAN_CHI_TIET_6_TUAN.md)

Đầu Tuần 6, kiểm tra đủ 6 file nhật ký, chạy lại kiểm thử, và nộp kèm báo cáo
hoặc link GitHub Actions theo yêu cầu bảo vệ.
