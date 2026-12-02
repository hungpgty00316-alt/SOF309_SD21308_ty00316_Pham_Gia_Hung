# Nhật ký AI — Selenium POM và TestNG (Y4)

## Yêu cầu

Dùng lại Page Object của tuần 3 để chạy các luồng POB bằng TestNG. Phân nhóm Smoke và Regression, chạy đăng nhập theo nhiều bộ dữ liệu và lưu ảnh khi ca thất bại.

## Thiết kế đã triển khai

- `testng.xml` chạy tuần tự và đăng ký `ScreenshotOnFailure`.
- `TestNgLoginScenarios` dùng `@DataProvider` cho hai vai trò. Khách hàng phải tới `/user/home`, còn tài khoản Shop phải tới `/shop`. Mật khẩu được đọc trong bài test để tránh xuất hiện trong tham số DataProvider của báo cáo.
- `TestNgProductScenarios` kiểm tra trang quản lý sản phẩm, tạo sản phẩm có tên riêng rồi xóa mềm. `dependsOnMethods` yêu cầu bước tạo đạt trước khi chạy bước xóa.
- Các ca Smoke được gắn thêm nhãn Regression để chạy lại trong đợt hồi quy. Profile Maven `selenium-ui` (tên trước đây là `testng-ui`) dùng báo cáo riêng với JUnit.
- Listener dùng `TakesScreenshot` để lưu PNG vào `screenshots/` khi Chrome còn mở. Tên ảnh chứa tên lớp và tên phương thức để tra ngược ca thất bại.

## Kết quả ngày 01/12/2026

- TestNG trên Tomcat local và Chrome Headless: **6 Pass, 0 Fail, 0 Skip**.
- Kiểm tra listener riêng với `-Dgroups=smoke` và tên tài khoản cố ý sai. TestNG chạy đúng 3 lượt Smoke, ghi nhận 1 ca lỗi dự kiến và tạo ảnh PNG hợp lệ trong `screenshots/`.
- Maven mặc định: **24 unit test Pass**. Bốn ca Selenium JUnit được bỏ qua khi chưa bật `ui.enabled`.
- Báo cáo TestNG nằm trong `target/testng-reports/`.

Tài liệu đối chiếu [TestNG](https://testng.org/) và [Maven Surefire](https://maven.apache.org/surefire/maven-surefire-plugin/examples/testng.html).