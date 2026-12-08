# Báo cáo kết quả kiểm thử

**Ngày rà soát:** 06/12/2026  
**Commit nguồn:** `f1e505a` (`Merge branch 'main'...`)  
**Môi trường:** Windows, Maven Wrapper 3.9.16, JDK 25, SQL Server/Tomcat chưa cấu hình cho lượt này.

## Kết quả lượt rà soát hiện tại

| Lệnh / bước | Kết quả |
|---|---|
| `./mvnw.cmd --batch-mode -DskipTests clean package` | **BUILD SUCCESS** (chạy lại sau khi chuyển cấu hình SMTP/SePay sang mẫu). Biên dịch 73 tệp ứng dụng và 14 tệp test, đóng gói `target/ROOT.war`. Test bị bỏ qua theo đúng `-DskipTests`. |
| `./mvnw.cmd --batch-mode clean test` | Chưa hoàn tất. `AppConfigTest` ghi nhận 4 test pass; Surefire bắt đầu `ChiTietGioHangControllerTest` nhưng không xuất báo cáo kết thúc. Lệnh đã được dừng sau khi không có tiến triển. Lần đầu có thông báo pipe attach của Java; chưa xác nhận đây là nguyên nhân gốc. |
| `./mvnw.cmd --batch-mode -DforkCount=0 -Dtest=ChiTietGioHangControllerTest test` | Chưa hoàn tất trong môi trường hiện tại; không có báo cáo kết thúc. Lệnh đã được dừng. |
| Selenium/TestNG với web và DB | Chưa chạy trong lượt này. Chưa cấu hình Tomcat, SQL Server test hoặc tài khoản admin. |

> Không xem build `-DskipTests` là test pass. Không ghi lượt Maven chưa hoàn tất thành Pass.

## Báo cáo cũ có trong ZIP đính kèm

Các con số dưới đây lấy từ `target/surefire-reports/` bên trong ZIP người dùng gửi, nên chỉ mô tả artifact cũ:

| Nhóm | Tests run | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| `AppConfigTest` | 4 | 0 | 0 | 0 |
| `ChiTietGioHangControllerTest` | 47 | 0 | 0 | 0 |
| `KhachHangControllerTest` | 42 | 0 | 0 | 0 |
| `LoginControllerTest` | 45 | 0 | 0 | 0 |
| `RegisterControllerTest` | 24 | 0 | 0 | 0 |
| **Tổng JUnit trong artifact cũ** | **162** | **0** | **0** | **0** |
| `TestSuite` (TestNG) | 36 | 0 | 0 | 36 |

## Kết luận và việc cần làm

- Build WAR thành công trên máy này.
- Lượt chạy unit test mới chưa có kết quả hoàn chỉnh; cần chẩn đoán vì sao test class không kết thúc rồi chạy lại và kiểm tra báo cáo Surefire. Thông báo attach chỉ là dấu hiệu, chưa đủ để kết luận nguyên nhân.
- Muốn xác nhận UI CRUD/đăng nhập Admin, cần Tomcat đang chạy, SQL Server thử nghiệm có schema/dữ liệu và thông tin tài khoản thử nghiệm truyền qua system properties. Không commit thông tin đăng nhập.
- Muốn xác nhận tuần 5, cần push commit và mở tab Actions để kiểm tra run xanh cùng artifact. Lượt này không push lên GitHub.
- Gói bàn giao dùng file mẫu cấu hình và không mang theo giá trị SMTP/SePay đã điền trong source ban đầu.
