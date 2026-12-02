# Nhật ký AI — Phân tích lỗi Selenium khi xóa sản phẩm

## 1. Ngữ cảnh

Ngày 01/12/2026, ca `CrudTest.createsAndRemovesProduct` chạy bằng Selenium trên Chrome Headless và Tomcat local. Web đã thêm sản phẩm thành công, nhưng Selenium hết thời gian chờ nút xác nhận xóa.

## 2. Dữ liệu đưa vào phân tích

Trích log Maven của lần chạy có lỗi, lược bỏ thông tin phiên trình duyệt.

```text
org.openqa.selenium.TimeoutException:
Expected condition failed: waiting for element to be clickable: By.id: pobGcConfirmBtn
(tried for 10 second(s) with 500 milliseconds interval)
    at com.poly.sof309.ui.pages.CrudPage.click(CrudPage.java:61)
    at com.poly.sof309.ui.pages.CrudPage.deleteProduct(CrudPage.java:38)
    at com.poly.sof309.ui.tests.CrudTest.createsAndRemovesProduct(CrudTest.java:29)
```

Nội dung yêu cầu được tóm tắt từ quá trình xử lý: đối chiếu locator trong `CrudPage` với JavaScript dựng hộp thoại trên trang sản phẩm rồi chạy lại để xác nhận.

## 3. Nguyên nhân và cách sửa

Trang quản lý sản phẩm tải `dashboard-theme.js` rồi tải `pob-dialog.js`. Cả hai khai báo `window.pobConfirm`. Hàm được tải sau dựng hộp thoại với lớp `.pob-dialog-overlay` và nút `.pob-btn-ok` hoặc `.pob-btn-danger`. Locator cũ tìm ID của hộp thoại do tệp tải trước dựng, nên Selenium không tìm thấy nút mặc dù hộp thoại đã mở.

Sửa [CrudPage.java](../../src/test/java/com/poly/sof309/ui/pages/CrudPage.java) để tìm nút bên trong hộp thoại đang dùng.

```java
click(By.cssSelector(".pob-dialog-overlay .pob-btn-ok, .pob-dialog-overlay .pob-btn-danger"));
```

## 4. Xác minh sau khi sửa

- Lần chạy Maven ban đầu ghi 26 lượt đạt và 1 lượt lỗi.
- Lần chạy lại sau khi sửa locator ghi **27 Pass, 0 Fail, 0 Errors, 0 Skip**, gồm 24 unit test và 3 ca Selenium tại thời điểm đó.
- Sản phẩm thử còn sót từ lần lỗi đã được chuyển vào thùng rác bằng chức năng xóa mềm của ứng dụng. Phản hồi xác nhận chuyển đến `/shop/products?success=delete`.
