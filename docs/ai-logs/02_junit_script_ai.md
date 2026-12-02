# Nhật ký AI — Viết Unit Test cho Controller (Tuần 2, Y3)

## 1. Ngữ cảnh và mục tiêu

Dùng JUnit 5 và Mockito để kiểm tra logic của `DangKyServlet` và `DangNhapServlet`. Các ca unit test dùng request, response và bộ chuyển tiếp JSP giả lập để kiểm tra phản hồi của servlet mà không cần mở trình duyệt hoặc khởi động Tomcat.

## 2. Câu lệnh đã gửi cho AI

Nội dung dưới đây được tóm tắt từ [nhật ký thiết kế ban đầu](01_test_design_ai.md#2-câu-lệnh-đã-gửi-cho-ai-prompt).

> Viết unit test cho controller đăng ký và đăng nhập. Dùng `@ParameterizedTest` và `@CsvSource` để kiểm tra giá trị biên của form. Dùng `assertThrows()` để kiểm tra ngoại lệ và chạy Maven để xác nhận kết quả.

## 3. Kết quả AI hỗ trợ viết

| File | Nội dung đã triển khai |
| --- | --- |
| [DangKyServletTest.java](../../src/test/java/com/poly/sof309/controllers/DangKyServletTest.java) | Kiểm tra giá trị biên của username và mật khẩu, mật khẩu xác nhận không khớp và trường hợp thiếu tham số mật khẩu. |
| [DangNhapServletTest.java](../../src/test/java/com/poly/sof309/controllers/DangNhapServletTest.java) | Kiểm tra thông báo khi mở trang đăng nhập và phản hồi khi giới hạn số lần thử đã được áp dụng. |
| [DangKyServletTestHarness.java](../../src/test/java/org/example/controllers/DangKyServletTestHarness.java) và [DangNhapServletTestHarness.java](../../src/test/java/org/example/controllers/DangNhapServletTestHarness.java) | Cho phép các lớp test gọi `doGet()` và `doPost()` mà vẫn giữ phạm vi truy cập của servlet. |

Ví dụ rút từ code hiện tại về cách xác nhận ngoại lệ.

```java
assertThrows(NullPointerException.class, () -> RateLimitUtil.getClientIp(null));
```

## 4. Rà soát và chỉnh sửa

- Khi thiếu tham số mật khẩu, phiên bản ban đầu gọi `trim()` trên giá trị `null`. Servlet đã được sửa để xử lý giá trị thiếu. Bài test hiện xác nhận thông báo yêu cầu nhập mật khẩu.
- Các ca dữ liệu biên dùng bảng `@CsvSource` để cùng một phương thức kiểm thử chạy với nhiều đầu vào và đối chiếu thông báo tương ứng.
- Dòng `assertThrows()` hiện xác nhận `NullPointerException` khi truyền request `null` vào hàm lấy IP. Yêu cầu kiểm thử một ngoại lệ nghiệp vụ cụ thể vẫn cần bổ sung.

## 5. Kết quả Maven đã lưu

| Lớp test | Pass | Fail | Skip |
| --- | ---: | ---: | ---: |
| `DangKyServletTest` | 17 | 0 | 0 |
| `DangNhapServletTest` | 5 | 0 | 0 |
| `SampleControllerTest` | 2 | 0 | 0 |
| **Tổng unit test** | **24** | **0** | **0** |

Số liệu lấy từ các báo cáo đã có trong `target/surefire-reports/`. Nhật ký này tổng hợp quá trình và kết quả từ repo hiện tại. Các mục trên diễn giải phần hỗ trợ của AI dựa trên nhật ký thiết kế và mã nguồn đã lưu.
