# KẾ HOẠCH KIỂM THỬ — QUẢN LÝ QUÁN CÀ PHÊ

## 1. Mục tiêu

Xác minh build và các hành vi được mô tả trong [SPECIFICATIONS.md](SPECIFICATIONS.md), tập trung vào đăng nhập/đăng ký, khách hàng, chi tiết giỏ hàng, cấu hình cơ sở dữ liệu và các luồng UI hiện đã có tự động hóa. Phân biệt rõ kết quả test đã chạy với ca mới chỉ được đề xuất.

## 2. Phạm vi

### Đã có test tự động trong repository

- JUnit 5 + Mockito: cấu hình JDBC, LoginServlet, RegisterServlet, KhachHangServlet, ChiTietGioHangServlet.
- Selenium + TestNG: tải trang đăng nhập/đăng ký, điều hướng giữa hai trang, đăng nhập sai, validation trình duyệt khi thiếu họ tên/mật khẩu ngắn, và CRUD khách hàng.
- TestNG suite: các nhóm `smoke` và `regression` trong `testng.xml`.

### Cần bổ sung hoặc kiểm thử riêng trước khi nghiệm thu

- Phân quyền đầy đủ cho từng vai trò và URL.
- Các phân hệ sản phẩm, nhân viên, tài khoản, khuyến mãi, đơn hàng, hóa đơn, giao hàng và dashboard.
- Integration test với SQL Server; kiểm thử nghiệp vụ end-to-end thanh toán/webhook.
- Trường hợp đăng nhập thành công và đăng ký thực tế qua UI, ngoài các ca có điều kiện chạy.
- Kiểm thử trình duyệt khác Chrome, thiết bị di động, hiệu năng và hệ thống thanh toán/SMTP thật.

Không xem các chức năng ở nhóm thứ hai là đã được kiểm thử chỉ vì chúng có trong ứng dụng.

## 3. Chiến lược

| Mức | Mục tiêu | Công cụ / cách chạy |
|---|---|---|
| Unit/controller | Kiểm tra đầu vào, kết quả, chuyển hướng, tương tác DAO và lỗi | JUnit 5, Mockito; test servlet không cần SQL Server thật |
| UI | Kiểm tra tương tác trang trên trình duyệt | Selenium 4, TestNG, Chrome; dùng Page Object |
| Build/regression | Biên dịch, chạy JUnit và TestNG suite, đóng gói WAR | Maven Wrapper, Surefire |
| Integration/E2E | Xác minh dữ liệu thật, phân quyền và luồng mua hàng/thanh toán | Chưa có đầy đủ trong bộ test; cần môi trường SQL Server riêng và dữ liệu thử nghiệm |

### Ưu tiên

- **P1:** đăng nhập/đăng ký, phân quyền, tính tiền và lưu đơn, tính toàn vẹn dữ liệu.
- **P2:** CRUD khách hàng/sản phẩm/nhân viên/khuyến mãi, xử lý đơn.
- **P3:** hiển thị, thông báo, responsive và tiện ích.

## 4. Môi trường và dữ liệu

| Thành phần | Yêu cầu |
|---|---|
| JDK | 25 |
| Web container | Tomcat 10.1+; ứng dụng được đóng gói thành `target/ROOT.war` |
| CSDL | SQL Server; dùng database thử nghiệm riêng nếu chạy UI/CRUD hoặc integration test |
| Trình duyệt | Chrome; Selenium chạy headless khi đặt `-Dheadless=true` hoặc `CI=true` |
| URL mặc định | `http://localhost:8080` (ứng dụng deploy dưới context root) |
| Tài khoản quản trị | Chỉ cung cấp qua `-Dadmin.user` và `-Dadmin.pass`; không ghi mật khẩu vào tài liệu |

Thiết lập DB bằng environment variables (`DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME`, `DB_PASSWORD`...) hoặc Java system properties tương ứng. Thông tin đăng nhập DB phải là thông tin dùng riêng cho môi trường test.

## 5. Cách chạy

Từ PowerShell trên Windows:

```powershell
.\mvnw.cmd --batch-mode clean verify
```

Chạy UI test với ứng dụng đã deploy:

```powershell
.\mvnw.cmd --batch-mode verify `
  "-Dbase.url=http://localhost:8080" `
  "-Dui.required=true" `
  "-Dheadless=true"
```

Để chạy các ca UI cần tài khoản quản trị và SQL Server, truyền thêm `-Dui.db=true`, `-Dadmin.user=<user>` và `-Dadmin.pass=<password>`. Không dùng dữ liệu/mật khẩu sản xuất. Khi không có ứng dụng, UI test mặc định bị **Skip**; `-Dui.required=true` biến điều kiện này thành lỗi để CI không báo thành công do bỏ qua toàn bộ UI.

Kết quả Maven nằm trong `target/surefire-reports/`; ảnh chụp UI khi lỗi được lưu trong `screenshots/`.

## 6. CI và giới hạn môi trường hiện tại

Workflow `.github/workflows/test.yml` dùng JDK 25, build WAR, khởi động Tomcat, chạy `verify` ở headless mode và tải báo cáo/ảnh làm artifact. Workflow hiện khai báo các biến `DB_*` nhưng **không khởi tạo dịch vụ SQL Server**. Vì vậy, các test yêu cầu dữ liệu DB hoặc tài khoản quản trị không được xem là đã xác nhận chỉ từ việc workflow chạy; cần cấu hình DB thử nghiệm/secret phù hợp và kiểm tra rõ test nào bị skip.

## 7. Tiêu chí vào / ra

### Bắt đầu

- JDK 25 và Chrome sẵn sàng; Maven Wrapper chạy được.
- Đã deploy ứng dụng nếu chạy Selenium; DB thử nghiệm có sẵn nếu ca cần dữ liệu thật.
- Test data không dùng chung với dữ liệu thật.

### Kết thúc

- Build và các test bắt buộc kết thúc thành công; không có test bắt buộc bị skip ngoài kế hoạch.
- Báo cáo ghi riêng số **Pass / Fail / Skip**, lỗi mở và môi trường thực thi.
- Mọi ca P1 trong phạm vi nghiệm thu đã chạy; hành vi chưa có test được ghi nhận là rủi ro/việc cần làm, không tính là Pass.
- Không kết luận pipeline “xanh” hoặc toàn hệ thống đạt nếu chưa kiểm tra artifact và trạng thái test tương ứng.

## 8. Báo cáo lỗi

Mỗi lỗi cần có mã test, môi trường/build, bước tái hiện, dữ liệu đã dùng, kết quả mong đợi/thực tế, log và ảnh chụp nếu có. Sau khi sửa lỗi, chạy lại ca lỗi và nhóm regression liên quan.
