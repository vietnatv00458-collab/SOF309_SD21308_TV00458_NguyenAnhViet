# BỘ KỊCH BẢN KIỂM THỬ (TEST CASES)

**Dự án:** Quản lý Quán Cafe  
**Sinh viên:** Nguyễn Anh Việt - TV00458

| Test Case ID | Chức năng | Mô tả ca kiểm thử | Loại test (Pos/Neg) | Các bước thực hiện | Dữ liệu kiểm thử (Test Data) | Kết quả mong đợi | Trạng thái (Pass/Fail) |
| :---: | :---: | :--- | :---: | :--- | :--- | :--- | :---: |
| **TC_AUTH_01** | Đăng nhập | Đăng nhập thành công bằng tài khoản hợp lệ | Positive | 1. Mở `/login`<br>2. Nhập tên đăng nhập/số điện thoại và mật khẩu<br>3. Bấm Đăng nhập | Tài khoản hợp lệ | Chuyển đến trang chủ tương ứng với vai trò | Pass |
| **TC_AUTH_02** | Đăng nhập | Đăng nhập thất bại bằng thông tin sai | Negative | 1. Mở `/login`<br>2. Nhập tài khoản hoặc mật khẩu sai<br>3. Bấm Đăng nhập | `khongtontai` / `sai123` | Hiển thị thông báo tài khoản hoặc mật khẩu không đúng | Pass |
| **TC_AUTH_03** | Đăng ký | Đăng ký khách hàng với dữ liệu hợp lệ | Positive | 1. Mở `/register`<br>2. Nhập họ tên, số điện thoại, email, địa chỉ, mật khẩu và xác nhận mật khẩu<br>3. Bấm Đăng ký | Họ tên hợp lệ; SĐT mới; mật khẩu `123456` | Tạo tài khoản khách hàng và chuyển đến trang cửa hàng | Pass |
| **TC_AUTH_04** | Đăng ký | Đăng ký thất bại khi mật khẩu xác nhận không khớp | Negative | 1. Mở `/register`<br>2. Nhập hai mật khẩu khác nhau<br>3. Bấm Đăng ký | `123456` / `654321` | Hiển thị “Xác nhận mật khẩu không khớp!” và không tạo tài khoản | Pass |
| **TC_AUTH_05** | Đăng ký | Đăng ký thất bại khi số điện thoại đã tồn tại | Negative | 1. Mở `/register`<br>2. Nhập số điện thoại đã có tài khoản<br>3. Bấm Đăng ký | Số điện thoại đã đăng ký | Hiển thị yêu cầu đăng nhập bằng số điện thoại | Pass |
| **TC_PRODUCT_01** | Sản phẩm | Thêm sản phẩm hợp lệ | Positive | 1. Mở `/sanpham?action=add`<br>2. Nhập tên, loại, size, đơn giá và tồn kho<br>3. Bấm Lưu | Cà phê sữa; 35000; 20 | Lưu sản phẩm và hiển thị trong danh sách | Pass |
| **TC_PRODUCT_02** | Sản phẩm | Thêm sản phẩm không có tên | Negative | 1. Mở form thêm sản phẩm<br>2. Để trống tên<br>3. Bấm Lưu | Tên `""` | Hiển thị “Tên sản phẩm không được để trống!” và không lưu | Pass |
| **TC_PRODUCT_03** | Sản phẩm | Thêm sản phẩm với đơn giá âm | Negative | 1. Mở form thêm sản phẩm<br>2. Nhập đơn giá âm<br>3. Bấm Lưu | Đơn giá `-1000` | Hiển thị “Đơn giá không được nhỏ hơn 0!” và không lưu | Pass |
| **TC_PRODUCT_04** | Sản phẩm | Thêm sản phẩm với tồn kho không phải số nguyên | Negative | 1. Mở form thêm sản phẩm<br>2. Nhập tồn kho không phải số nguyên<br>3. Bấm Lưu | Số lượng `abc` | Hiển thị “Số lượng tồn phải là số nguyên!” | Pass |
| **TC_CART_01** | Giỏ hàng | Thêm giỏ hàng cho khách hàng tồn tại | Positive | 1. Mở `/giohang?action=add`<br>2. Nhập mã giỏ hàng và mã khách hàng hợp lệ<br>3. Bấm Lưu | Mã giỏ hàng mới; mã khách hàng tồn tại | Tạo giỏ hàng thành công | Pass |
| **TC_CART_02** | Giỏ hàng | Thêm giỏ hàng với mã khách hàng không tồn tại | Negative | 1. Mở form giỏ hàng<br>2. Nhập mã khách hàng không tồn tại<br>3. Bấm Lưu | Mã khách hàng `KH999999` | Hiển thị “Mã khách hàng không tồn tại!” và không lưu | Pass |
| **TC_ORDER_01** | Đặt hàng | Tạo đơn hàng hợp lệ | Positive | 1. Mở `/dathang?action=add`<br>2. Nhập mã đơn, mã khách hàng, tổng tiền và trạng thái hợp lệ<br>3. Bấm Lưu | Tổng tiền `100000`; trạng thái hợp lệ | Tạo đơn hàng và hiển thị trong danh sách | Pass |
| **TC_ORDER_02** | Đặt hàng | Tạo đơn hàng với tổng tiền âm | Negative | 1. Mở form đặt hàng<br>2. Nhập tổng tiền âm<br>3. Bấm Lưu | Tổng tiền `-50000` | Hiển thị lỗi tổng tiền không âm và không lưu | Pass |
| **TC_ORDER_03** | Đặt hàng | Chỉnh sửa đơn đang làm hoặc đã hoàn thành | Negative | 1. Mở đơn có trạng thái đang làm hoặc đã hoàn thành<br>2. Bấm Chỉnh sửa | Đơn không cho phép sửa | Hiển thị thông báo khóa chỉnh sửa | Pass |
| **TC_CONFIG_01** | Cấu hình | Lấy JDBC URL từ thuộc tính SQL Server | Positive | Chạy `AppConfigTest` | Host, port, instance và database hợp lệ | JDBC URL khớp cấu hình đầu vào | Pass |
| **TC_CONFIG_02** | Cấu hình | JDBC URL rõ ràng được ưu tiên | Positive | Chạy `AppConfigTest` với `db.jdbc.url` | URL SQL Server rõ ràng | Hệ thống dùng URL rõ ràng thay vì cấu hình từng phần | Pass |

