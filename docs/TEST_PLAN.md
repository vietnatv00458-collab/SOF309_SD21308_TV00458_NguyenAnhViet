# KẾ HOẠCH KIỂM THỬ (TEST PLAN)

* **Dự án:** Quản lý Quán Cafe
* **Sinh viên:** Nguyễn Anh Việt - TV00458
* **Công nghệ:** Java 25, Jakarta Servlet/JSP, SQL Server, JUnit 5, Selenium WebDriver
* **URL kiểm thử:** `http://localhost:8080/login`
* **Build:** Maven Wrapper bằng lệnh `./mvnw.cmd --batch-mode clean verify`

---

## 1. MỤC TIÊU KIỂM THỬ
* Kiểm tra validation và luồng xử lý của đăng ký, đăng nhập và CRUD sản phẩm.
* Kiểm tra chuyển hướng và phân quyền theo vai trò khách hàng, nhân viên hoặc quản lý.
* Kiểm thử cấu hình kết nối SQL Server bằng JUnit 5.
* Kiểm thử giao diện bằng Selenium WebDriver và Page Object Model.
* Đảm bảo build Maven, Unit Test và CI/CD chạy thành công.

## 2. PHẠM VI KIỂM THỬ
* **In-Scope:** Đăng ký, đăng nhập, đăng xuất, quản lý sản phẩm, giỏ hàng, đặt hàng, khuyến mãi, khách hàng và nhân viên.
* **UI:** Form nhập liệu, thông báo lỗi, điều hướng và hiển thị danh sách.
* **Backend:** Validation dữ liệu, truy xuất cơ sở dữ liệu và xử lý lỗi.
* **Out-of-Scope:** Kiểm thử hiệu năng, cân bằng tải, kiểm toán bảo mật chuyên sâu và thanh toán bên thứ ba thực tế.

## 3. CHIẾN LƯỢC VÀ MÔI TRƯỜNG
* **Unit Test:** JUnit 5 kiểm tra logic cấu hình và nghiệp vụ.
* **UI Automation:** Selenium 4 chạy Chrome ở local; chế độ headless khi biến môi trường `CI=true`.
* **Dữ liệu:** Không commit mật khẩu; sử dụng biến môi trường hoặc Java system properties cho SQL Server.
* **Môi trường:** JDK 25, Apache Tomcat 10.1+, SQL Server và Maven Wrapper.

## 4. TIÊU CHÍ NHẬN
* Các test case mức bắt buộc đạt 100% Pass.
* Không còn lỗi nghiêm trọng hoặc chặn luồng chính.
* `mvnw.cmd --batch-mode clean verify` kết thúc với trạng thái thành công.
* Pipeline GitHub Actions báo xanh và lưu báo cáo kiểm thử khi chạy.
