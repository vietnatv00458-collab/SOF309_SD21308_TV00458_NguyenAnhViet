# ĐẶC TẢ HỆ THỐNG QUẢN LÝ QUÁN CÀ PHÊ

## 1. Thông tin chung

| Thuộc tính | Giá trị |
|---|---|
| Tên hệ thống | Quản lý quán cà phê (`QuanLyCafe`) |
| Sinh viên | Nguyễn Anh Việt — TV00458 |
| Maven | `com.poly:sof309-assignment:1.0-SNAPSHOT`, đóng gói WAR |
| Java | Java 25 |
| Web | Jakarta Servlet 6, JSP/JSTL |
| Persistence | Jakarta Persistence 3.1, Hibernate 6.6 |
| Cơ sở dữ liệu | Microsoft SQL Server; tên mặc định `QuanLyCafe` |
| URL local khi deploy `ROOT.war` | `http://localhost:8080/login` |

Đặc tả này mô tả phạm vi và hành vi có căn cứ từ mã nguồn hiện tại. Những chức năng có servlet hoặc giao diện nhưng chưa có kiểm thử tương ứng được ghi là **chưa được kiểm chứng**, không được xem là đã nghiệm thu.

## 2. Mục tiêu và phạm vi

Hệ thống phục vụ quản trị quán và đặt hàng trực tuyến:

- Quản lý khách hàng, nhân viên, tài khoản, sản phẩm, lịch sử giá và khuyến mãi.
- Hiển thị cửa hàng, giỏ hàng/chi tiết giỏ, đặt hàng, hóa đơn và quy trình xử lý đơn.
- Hỗ trợ phiên thanh toán, mã giảm giá, lựa chọn nhận tại quán hoặc giao hàng.
- Cung cấp trang tổng quan, đăng nhập, đăng ký, đăng xuất và khôi phục mật khẩu.

Các luồng thanh toán thực tế với ngân hàng/SePay, tích hợp SMTP thực, hiệu năng tải lớn và vận hành ngoài môi trường thử nghiệm không thuộc phạm vi xác nhận của bộ test hiện có.

## 3. Vai trò và truy cập

| Vai trò | Hành vi chính theo bộ lọc truy cập |
|---|---|
| Khách chưa đăng nhập | Truy cập trang đăng nhập/đăng ký, trang cửa hàng và tài nguyên công khai |
| Khách hàng | Truy cập cửa hàng và các trang dành cho khách hàng |
| Nhân viên | Truy cập trang nhân viên, đơn hàng được phân công, hóa đơn; xem một số danh mục |
| Giao hàng | Truy cập trang và đơn hàng giao hàng, hóa đơn |
| Quản lý | Truy cập dashboard và các chức năng quản trị |

Khi truy cập đường dẫn bị hạn chế, `AuthFilter` chuyển hướng người dùng về trang phù hợp với vai trò hoặc về `/login`. Quyền cụ thể cần được kiểm thử trên từng URL và thao tác; bảng này không thay thế kiểm thử phân quyền.

## 4. Yêu cầu chức năng

| Mã | Yêu cầu |
|---|---|
| FR-AUTH-01 | Cho phép đăng nhập bằng định danh được hỗ trợ (số điện thoại hoặc tên đăng nhập) và mật khẩu. |
| FR-AUTH-02 | Đăng nhập thành công lưu tài khoản/vai trò vào session và chuyển đến trang theo vai trò; khách hàng có thể quay lại `returnUrl` nội bộ hợp lệ. |
| FR-AUTH-03 | Đăng nhập sai hiển thị thông báo lỗi; lỗi truy cập cơ sở dữ liệu được phản hồi bằng thông báo lỗi thay vì đăng nhập thành công. |
| FR-REG-01 | Cho phép đăng ký tài khoản khách hàng; họ tên, số điện thoại và mật khẩu là trường bắt buộc. |
| FR-REG-02 | Mật khẩu xác nhận phải khớp và mật khẩu phải có ít nhất 6 ký tự. |
| FR-REG-03 | Không tạo tài khoản mới nếu số điện thoại đã gắn với một tài khoản; khách hàng đã có hồ sơ nhưng chưa có tài khoản có thể được liên kết theo mã khách hàng hiện có. |
| FR-KH-01 | Quản lý danh sách, thêm, sửa và xóa khách hàng; mã khách hàng và họ tên là bắt buộc khi tạo. |
| FR-KH-02 | Từ chối mã khách hàng trùng; không xóa khách hàng còn lịch sử giao dịch. |
| FR-SP-01 | Quản lý danh sách/tìm kiếm, thêm, sửa và xóa sản phẩm; tên sản phẩm bắt buộc, đơn giá và tồn kho không được âm. |
| FR-SP-02 | Tệp ảnh sản phẩm được nhận qua multipart; giới hạn cấu hình là 5 MB cho tệp và 10 MB cho request. |
| FR-CTGH-01 | Tạo/cập nhật chi tiết giỏ hàng với số lượng nguyên dương, đơn giá không âm và các mã tham chiếu hợp lệ. |
| FR-CTGH-02 | Không cho thêm, sửa hoặc xóa chi tiết thuộc đơn đã thanh toán/khóa. |
| FR-PAY-01 | Tạo và truy vấn phiên thanh toán; từ chối yêu cầu thiếu khách hàng, giỏ hàng hợp lệ hoặc địa chỉ giao hàng khi chọn giao hàng. |
| FR-PAY-02 | Có thể áp dụng khuyến mãi đang hiệu lực; kết quả phiên trả về dưới dạng JSON. |
| FR-MGMT-01 | Cung cấp các phân hệ quản lý khuyến mãi, nhân viên, tài khoản, giỏ hàng, đơn hàng, hóa đơn, giao hàng và dashboard. Hành vi chi tiết cần được xác nhận bằng test chức năng/integration trước khi nghiệm thu. |

## 5. Quy tắc và dữ liệu

- Tài khoản khách hàng mới được tạo với vai trò khách hàng; mật khẩu được băm trước khi lưu.
- Đăng ký trim dữ liệu đầu vào; email và địa chỉ có thể để trống.
- Sản phẩm có mã được sinh lại nếu mã gửi lên trống hoặc đã tồn tại.
- Chi tiết giỏ hàng phải tham chiếu đến giỏ hàng, sản phẩm và size tồn tại; số lượng phải lớn hơn 0.
- Phiên thanh toán áp dụng mã giảm giá phải tìm thấy khuyến mãi còn hiệu lực. Hình thức giao hàng yêu cầu có địa chỉ.
- Cấu hình SQL Server nhận Java system properties hoặc environment variables. `DB_USERNAME` và `DB_PASSWORD` (hoặc `db.username` và `db.password`) là bắt buộc; không ghi thông tin xác thực thật vào tài liệu hoặc kho mã.

## 6. Kiến trúc và điểm vào chính

Luồng xử lý chính: trình duyệt → `AuthFilter` → servlet → DAO/service → SQL Server → JSP. Một số điểm vào:

| Nhóm | URL |
|---|---|
| Xác thực | `/login`, `/register`, `/logout`, `/forgot-password` |
| Quản trị | `/dashboard`, `/khachhang`, `/nhanvien`, `/taikhoan`, `/sanpham`, `/khuyenmai` |
| Đơn hàng | `/giohang`, `/chitietgiohang`, `/dathang`, `/hoadon`, `/chitiethoadon` |
| Khách hàng / nhân viên | `/customer-shop`, `/customer-portal`, `/nhanvien-home`, `/nhanvien-donhang`, `/giaohang-home`, `/giaohang-donhang` |
| Thanh toán | `/payment-session`, `/sepay-ipn`, `/sepay-webhook` |

## 7. Công nghệ kiểm thử và giới hạn đặc tả

- Unit/controller test: JUnit 5 và Mockito.
- UI test: Selenium WebDriver với TestNG, Page Object Model, Chrome.
- Build yêu cầu JDK 25; WAR có tên `ROOT.war`.
- Các hành vi được khẳng định ở đây cần được đối chiếu lại khi nghiệp vụ thay đổi. Các chức năng chưa có test không được suy diễn là hoạt động đúng chỉ từ việc có URL hoặc servlet.
