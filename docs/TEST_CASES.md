# BỘ CA KIỂM THỬ — QUẢN LÝ QUÁN CÀ PHÊ

## 1. Quy ước

- Các ca dưới đây được lập theo test source hiện có và [SPECIFICATIONS.md](SPECIFICATIONS.md).
- **Chưa chạy khi rà soát** nghĩa là đã tìm thấy test tương ứng trong repository nhưng tài liệu này không xác nhận kết quả chạy gần nhất. Không ghi Pass nếu chưa có báo cáo chạy.
- **Có điều kiện** nghĩa là test cần ứng dụng/DB/tài khoản cấu hình; nếu thiếu điều kiện, test có thể bị Skip.
- Test source chính: `src/test/java/com/poly/sof309/` (JUnit controller/config và Selenium TestNG).

## 2. Ca có test tự động trong repository

| ID | Phân hệ / ca kiểm thử | Dữ liệu / điều kiện | Kết quả mong đợi | Test tự động hiện có | Trạng thái |
|---|---|---|---|---|---|
| TC-CFG-01 | Sinh JDBC URL từ cấu hình SQL Server | Host, port, instance, database và tùy chọn kết nối | URL được tạo đúng theo cấu hình; named instance không tự thêm port mặc định | `AppConfigTest.jdbcUrlUsesConfiguredSqlServerSettings`, `namedInstanceUsesSqlServerInstanceResolutionWithoutDefaultPort` | Chưa chạy khi rà soát |
| TC-CFG-02 | JDBC URL tường minh được ưu tiên | Có `db.jdbc.url` và `db.host` | Dùng URL tường minh | `AppConfigTest.explicitJdbcUrlTakesPrecedence` | Chưa chạy khi rà soát |
| TC-CFG-03 | Đọc thông tin đăng nhập DB từ system properties | `db.username`, `db.password` | Trả về đúng giá trị được cấu hình | `AppConfigTest.credentialsCanBeProvidedThroughSystemProperties` | Chưa chạy khi rà soát |
| TC-AUTH-01 | Chọn định danh đăng nhập và trim dữ liệu | Các kết hợp `loginId`, `sdt`, `username`; giá trị rỗng/khoảng trắng | Chọn theo thứ tự ưu tiên đã cài đặt; trim định danh và mật khẩu; giá trị trống thành `null` | `LoginControllerTest.loginId_resolutionOrder`, `password_isTrimmedAndBlankBecomesNull` | Chưa chạy khi rà soát |
| TC-AUTH-02 | Đăng nhập thành công và chuyển theo vai trò | Tài khoản giả lập cho quản lý, nhân viên, giao hàng, khách hàng | Lưu `user`/`role` vào session và chuyển đến trang chủ theo vai trò | `LoginControllerTest.success_redirectsByRole` | Chưa chạy khi rà soát |
| TC-AUTH-03 | Lưu số điện thoại đăng nhập trong session | Định danh 7, 8, 10, 15, 16 chữ số; ký tự chữ | Chỉ giá trị gồm 8–15 chữ số được lưu thành `loginPhone` | `LoginControllerTest.success_loginPhoneBoundary` | Chưa chạy khi rà soát |
| TC-AUTH-04 | Xử lý `returnUrl` của khách hàng | URL nội bộ, URL ngoài, `//host`, rỗng/khoảng trắng | Chỉ dùng đường dẫn nội bộ hợp lệ; trường hợp khác về trang chủ khách hàng | `LoginControllerTest.customer_returnUrlIsSanitized` | Chưa chạy khi rà soát |
| TC-AUTH-05 | Bỏ qua `returnUrl` với vai trò nội bộ | Quản lý, nhân viên, giao hàng; có `returnUrl` khách hàng | Chuyển về trang chủ của vai trò nội bộ | `LoginControllerTest.staff_ignoresReturnUrl` | Chưa chạy khi rà soát |
| TC-AUTH-06 | Đăng nhập sai | Tài khoản không tồn tại, mật khẩu sai, chuỗi đặc biệt | Hiện thông báo đăng nhập sai, forward về form, không tạo session | `LoginControllerTest.failure_showsErrorAndNoSession` | Chưa chạy khi rà soát |
| TC-AUTH-07 | Lỗi DAO khi đăng nhập | DAO ném lỗi runtime | Hiện thông báo lỗi kết nối; không tạo session | `LoginControllerTest.dbError_showsConnectionMessage` | Chưa chạy khi rà soát |
| TC-AUTH-08 | GET đăng nhập và lỗi xử lý request | GET `/login`, lỗi encoding/forward | GET hiển thị form; ngoại lệ tương ứng được kiểm tra theo test | `LoginControllerTest.get_showsLoginForm`, `post_badEncoding_throws`, `forwardFails_throwsServletException` | Chưa chạy khi rà soát |
| TC-REG-01 | Thiếu trường bắt buộc khi đăng ký | Họ tên, số điện thoại hoặc mật khẩu null/khoảng trắng | Báo lỗi trường bắt buộc; không lưu và không đăng nhập | `RegisterControllerTest.missingRequiredField_showsError` | Chưa chạy khi rà soát |
| TC-REG-02 | Xác nhận và độ dài mật khẩu | Mật khẩu không khớp; 5/6 ký tự; có khoảng trắng đầu/cuối | Từ chối mật khẩu không khớp hoặc dưới 6 ký tự; chấp nhận trường hợp hợp lệ | `RegisterControllerTest.passwordRules_boundaries` | Chưa chạy khi rà soát |
| TC-REG-03 | Tạo tài khoản khách hàng mới | Số điện thoại mới, dữ liệu hợp lệ | Lưu hồ sơ và tài khoản; mật khẩu đã băm; tạo session khách hàng và chuyển cửa hàng | `RegisterControllerTest.newCustomer_createsAccountAndLogsIn` | Chưa chạy khi rà soát |
| TC-REG-04 | Số điện thoại đã có tài khoản | Hồ sơ khách hàng có tài khoản | Báo yêu cầu đăng nhập; không tạo tài khoản trùng | `RegisterControllerTest.existingPhoneWithAccount_showsError` | Chưa chạy khi rà soát |
| TC-REG-05 | Hồ sơ có sẵn nhưng chưa có tài khoản | Số điện thoại tồn tại, tài khoản chưa tồn tại | Dùng lại mã khách hàng và giữ email/địa chỉ cũ nếu form bỏ trống | `RegisterControllerTest.existingCustomerWithoutAccount_reusesMaKHAndKeepsOldData` | Chưa chạy khi rà soát |
| TC-REG-06 | Cập nhật email/địa chỉ khi đăng ký | Khách đã có hồ sơ, form có giá trị mới | Dữ liệu mới được trim và dùng thay dữ liệu cũ | `RegisterControllerTest.existingCustomer_newEmailAndAddressOverrideOldOnes` | Chưa chạy khi rà soát |
| TC-REG-07 | Lỗi lưu đăng ký và lỗi đầu vào request | DAO lỗi; GET form; lỗi encoding/forward/tra cứu | Hiển thị lỗi lưu hoặc xử lý ngoại lệ theo hành vi servlet; không tạo session khi lưu thất bại | Các test `saveFails_*`, `get_showsRegisterForm`, `post_badEncoding_throws`, `forwardFails_throwsServletException`, `findByPhoneFails_propagates` trong `RegisterControllerTest` | Chưa chạy khi rà soát |
| TC-KH-01 | Xem danh sách và form khách hàng | Danh sách giả lập; action add/edit không hợp lệ/hợp lệ | Hiển thị danh sách/form; id không hợp lệ được xử lý theo servlet | `KhachHangControllerTest.list_showsAllCustomers`, `add_showsEmptyForm`, `edit_*` | Chưa chạy khi rà soát |
| TC-KH-02 | Thêm khách hàng thiếu/trùng dữ liệu | Thiếu mã/tên; mã đã tồn tại | Báo lỗi, không gọi lưu | `KhachHangControllerTest.create_missingRequired_showsError`, `create_duplicateMaKH_showsError` | Chưa chạy khi rà soát |
| TC-KH-03 | Thêm/cập nhật khách hàng hợp lệ | Giá trị có khoảng trắng, trường tùy chọn bỏ trống | Trim dữ liệu, lưu/cập nhật đúng và chuyển hướng theo nguồn | `KhachHangControllerTest.create_valid_trimsAndDefaultsToEmpty`, `create_redirectDependsOnSource`, `update_valid_updatesAndRedirects` | Chưa chạy khi rà soát |
| TC-KH-04 | Chặn xóa khách hàng có lịch sử | Khách có đơn hoặc hóa đơn | Hiện lỗi/redirect; không xóa khách hàng hoặc tài khoản | `KhachHangControllerTest.delete_withHistory_*` | Chưa chạy khi rà soát |
| TC-KH-05 | Xóa khách hàng không có lịch sử và lỗi xóa | Mã hợp lệ, mã rỗng, DAO lỗi | Xóa theo thứ tự; mã rỗng không xóa; lỗi DAO được phản hồi theo servlet | `KhachHangControllerTest.delete_noHistory_deletesCustomerThenAccount`, `delete_blankId_redirectsToList`, `delete_daoFails_redirectsWithError` | Chưa chạy khi rà soát |
| TC-CTGH-01 | Tạo chi tiết giỏ hàng hợp lệ | Giỏ/sản phẩm/size tồn tại; số lượng dương; giá không âm | Lưu chi tiết và chuyển hướng; trim dữ liệu, mã đơn rỗng thành null | `ChiTietGioHangControllerTest.insert_validForm_createsAndRedirects`, `insert_trimsInputAndNullsBlankMaDatHang` | Chưa chạy khi rà soát |
| TC-CTGH-02 | Thiếu trường, sai kiểu và giá trị biên | Mã/số lượng/giá rỗng, không phải số, số lượng 0/âm, giá âm/0 | Hiện lỗi phù hợp, không lưu dữ liệu sai | `ChiTietGioHangControllerTest.insert_missingRequiredField_showsError`, `insert_notANumber_showsError`, `insert_boundaryValues` | Chưa chạy khi rà soát |
| TC-CTGH-03 | Kiểm tra mã tham chiếu và đơn đã khóa | Giỏ, sản phẩm, size, đơn thiếu; mã trùng; đơn đã thanh toán | Báo lỗi và không thêm/sửa/xóa khi không hợp lệ hoặc đơn đã khóa | `ChiTietGioHangControllerTest.insert_businessRules`, `editOrDelete_lockedOrder_showsErrorOnList` | Chưa chạy khi rà soát |
| TC-CTGH-04 | Cập nhật và lỗi servlet/DAO | Giá trị hợp lệ/không hợp lệ; DAO/forward/encoding lỗi | Cập nhật hoặc phản hồi ngoại lệ đúng như test mô tả | `ChiTietGioHangControllerTest.update_boundaryValues` và các test `*_propagates*`/`insert_daoFails_isCaughtAndShownAsMessage` | Chưa chạy khi rà soát |
| TC-UI-01 | Tải trang đăng nhập/đăng ký và điều hướng | Tomcat và Chrome hoạt động | Các trang hiển thị; link đăng ký và quay lại đăng nhập điều hướng đúng | `LoginTest.loginPageLoads`, `LoginTest.registerLinkOpensRegisterPage`, `RegisterTest.registerPageLoads`, `RegisterTest.backLinkReturnsToLogin` | Chưa chạy khi rà soát |
| TC-UI-02 | Đăng nhập sai trên trình duyệt | Web chạy; truy cập `/login`; dữ liệu đăng nhập sai | Hiện lỗi và vẫn ở trang đăng nhập | `LoginTest.loginWithInvalidCredentialsShowsError` | Chưa chạy khi rà soát |
| TC-UI-03 | Validation HTML của đăng ký | Bỏ trống họ tên; mật khẩu ngắn | Trình duyệt chặn gửi form và đánh dấu input không hợp lệ | `RegisterTest.emptyFullNameIsBlockedByBrowser`, `shortPasswordIsBlockedByBrowser` | Chưa chạy khi rà soát |
| TC-UI-04 | Đăng nhập Admin, đăng ký sai xác nhận, CRUD khách hàng | Cần ứng dụng và SQL Server; CRUD cần `ui.db`, tài khoản quản trị | Kiểm tra redirect, lỗi xác nhận mật khẩu và chuỗi thêm/đọc/sửa/xóa khách hàng | `LoginTest.adminLoginRedirectsAwayFromLogin`, `RegisterTest.passwordMismatchShowsServerError`, các test trong `CrudTest` | Có điều kiện; chưa chạy khi rà soát |

## 3. Khoảng trống cần bổ sung

| ID | Ưu tiên | Ca cần thiết kế/thực hiện | Trạng thái |
|---|---|---|---|
| TC-GAP-01 | P1 | Ma trận phân quyền theo vai trò cho các URL quản trị, khách hàng, nhân viên và giao hàng | Chưa có bộ test đầy đủ |
| TC-GAP-02 | P1 | Đăng nhập/đăng ký UI thành công với DB thử nghiệm; xử lý tài khoản bị khóa/xóa nếu áp dụng | Chưa có test UI đầy đủ |
| TC-GAP-03 | P1 | Tạo phiên thanh toán → callback/webhook → lưu đơn/hóa đơn; kiểm tra chống xử lý lặp | Chưa có test E2E |
| TC-GAP-04 | P1 | Kiểm tra tổng tiền, voucher, tồn kho và rollback dữ liệu với SQL Server | Chưa có integration test |
| TC-GAP-05 | P2 | Validation và CRUD sản phẩm, nhân viên, tài khoản, khuyến mãi, đơn hàng, hóa đơn | Chưa có test tự động trong bộ test đã rà soát |
| TC-GAP-06 | P2 | Khôi phục mật khẩu/OTP, email thử nghiệm, giới hạn và hết hạn OTP | Chưa có test tương ứng trong bộ test đã rà soát |

## 4. Lưu kết quả lần chạy

Khi chạy test, cập nhật trạng thái từng ca bằng **Pass**, **Fail** hoặc **Skip**, kèm ngày chạy, commit/build, môi trường và liên kết tới báo cáo trong `target/surefire-reports/`. Không đổi trạng thái sang Pass chỉ dựa trên việc test source tồn tại hoặc workflow kết thúc.
