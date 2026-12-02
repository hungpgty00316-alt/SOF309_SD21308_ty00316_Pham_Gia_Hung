# Nhật ký AI — GitHub Actions chạy JUnit (Tuần 5, Y5)

## 1. Mục tiêu

Tự động chạy unit test của POB trên GitHub Actions và lưu báo cáo Maven để tải từ trang chi tiết của lần chạy.

## 2. Yêu cầu gửi cho AI

> phần 1 bạn làm giúp tôi

Phần 1 trong cuộc trao đổi là tạo workflow JUnit cho dự án và kiểm tra lệnh Maven trên máy local.

## 3. Workflow do AI hỗ trợ triển khai

- File [test.yml](../../.github/workflows/test.yml) kích hoạt khi push lên `main` hoặc `test`, hoặc khi có pull request.
- Job `junit` chạy trên Ubuntu với Java 17. Maven chọn các lớp khớp `*ControllerTest` hoặc `*ServletTest`.
- Bước upload lưu `target/surefire-reports/` thành artifact `junit-reports`. Bước này vẫn được gọi khi job có lỗi để lưu báo cáo nếu Maven đã tạo file.

## 4. Kiểm tra và kết quả thực tế

- **Máy local:** Maven chạy 24 lượt, 0 Fail, 0 Errors, 0 Skip.
- **GitHub Actions:** Sinh viên commit workflow với mã `e2bc84f` và đưa lên nhánh `test`. Ảnh chụp [lần chạy Test #2](https://github.com/hungpgty00316-alt/SOF309_SD21308_ty00316_Pham_Gia_Hung/actions/runs/46814844344) cho thấy pull request #1 kích hoạt workflow, job `junit` đạt **Success**, tổng thời gian **31 giây** và artifact `junit-reports` có dung lượng **9,71 KB**. Báo cáo XML trong artifact đã tải về xác nhận **24 Pass, 0 Fail, 0 Errors, 0 Skip**: 17 lượt đăng ký, 5 lượt đăng nhập và 2 lượt kiểm thử mẫu.
- **Cảnh báo:** GitHub báo `setup-java@v4` đã cũ và hai action đang nhắm Node.js 20. Lần chạy này vẫn thành công.

## 5. Bổ sung Selenium/TestNG vào workflow

- Nâng `setup-java` lên v5 và `upload-artifact` lên v7 để xử lý cảnh báo phiên bản ở lần chạy JUnit.
- Job `selenium` cài Chrome và ChromeDriver tương thích, đóng gói `ROOT.war`, nạp schema và dữ liệu mẫu vào SQL Server dùng riêng cho CI rồi khởi động Tomcat.
- Khi trang đăng nhập phản hồi, Maven chạy profiles `selenium-ui,ci-selenium` ở chế độ Chrome Headless. Artifact `selenium-testng-reports` chứa báo cáo TestNG và ảnh PNG khi listener ghi được ảnh lỗi.
- Kiểm tra local đã qua actionlint, 24 lượt JUnit và bước đóng gói WAR. Kết quả job Selenium trên GitHub cần được xác minh sau khi đẩy workflow mới.
