# ĐẶC TẢ NGHIỆP VỤ DỰ ÁN QUẢN LÝ QUÁN CAFE

## THÔNG TIN SINH VIÊN
* **Họ và tên:** Nguyễn Anh Việt
* **MSSV:** TV00458
* **Dự án:** Quản lý Quán Cafe

---

## 1. THÔNG TIN DỰ ÁN
* **Tên đề tài:** Hệ thống quản lý và đặt món tại quán cafe
* **Công nghệ:** Java 25, Jakarta Servlet 6, JSP, Hibernate/JPA, SQL Server, Maven
* **URL chạy local:** `http://localhost:8080/login`
* **Cơ sở dữ liệu:** `QuanLyCafe`
* **Vai trò:** Khách hàng, nhân viên, quản lý

## 2. NGHIỆP VỤ CHÍNH
* Quản lý tài khoản khách hàng và nhân viên.
* Đăng ký, đăng nhập, đăng xuất và khôi phục mật khẩu.
* Xem, tìm kiếm, thêm, sửa, xóa sản phẩm cà phê.
* Quản lý khách hàng, nhân viên, khuyến mãi, giỏ hàng và đặt hàng.
* Theo dõi trạng thái và chi tiết đơn hàng.
* Quản lý thanh toán, giao hàng và doanh thu trên dashboard.

## 3. QUY TẮC NGHIỆP VỤ (BUSINESS RULES)
* **Đăng ký:** Họ tên, số điện thoại và mật khẩu bắt buộc; mật khẩu tối thiểu 6 ký tự; xác nhận mật khẩu phải khớp; số điện thoại đã có tài khoản không được đăng ký lại.
* **Đăng nhập:** Nhận số điện thoại/tên đăng nhập và mật khẩu; thông tin sai hiển thị “Sai số điện thoại hoặc mật khẩu!”; tài khoản hợp lệ được chuyển đến trang tương ứng với vai trò.
* **Sản phẩm:** Tên sản phẩm bắt buộc; đơn giá không được âm; số lượng tồn phải là số nguyên và không âm; mã sản phẩm trùng được hệ thống tạo lại.
* **Giỏ hàng:** Mã giỏ hàng và mã khách hàng bắt buộc; mã khách hàng phải tồn tại; mã giỏ hàng không được trùng.
* **Đặt hàng:** Mã đặt hàng và mã khách hàng bắt buộc; tổng tiền không được âm; trạng thái đơn hàng phải thuộc danh mục hợp lệ.
* **Chỉnh sửa đơn hàng:** Đơn đang làm hoặc đã hoàn thành không được chỉnh sửa.
* **Xóa dữ liệu:** Hành động xóa quan trọng cần xác nhận trước và chỉ thực hiện với dữ liệu hợp lệ.
