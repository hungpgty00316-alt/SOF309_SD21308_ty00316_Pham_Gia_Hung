# Nhật ký AI — Rà soát mã kiểm thử JUnit và TestNG

## 1. Ngữ cảnh và yêu cầu

Rà soát unit test controller, Selenium Page Object và TestNG sau tuần 4. Kiểm tra từng assertion tác động đến kết luận Pass, cách dọn dữ liệu thử và chất lượng báo cáo. Yêu cầu người dùng được tóm tắt: rà soát phần đã có để lập minh chứng review và đề xuất tối ưu.

## 2. Kết quả rà soát

| Mức độ | Phát hiện | Đề xuất và cách kiểm chứng |
| --- | --- | --- |
| Trung bình | [TestNgProductScenarios.java](../../src/test/java/com/poly/sof309/ui/tests/TestNgProductScenarios.java#L35) gán `productToDelete` sau khi chờ sản phẩm xuất hiện. Nếu máy chủ đã lưu nhưng Selenium hết thời gian chờ, bước dọn dữ liệu thiếu tên để tìm sản phẩm. | Ghi tên thử trước khi gửi form và cho bước dọn kiểm tra sản phẩm đó có tồn tại hay không trước khi xóa mềm. Xác minh với một lượt bị ngắt sau khi lưu. |
| Trung bình | [SampleControllerTest.java](../../src/test/java/com/poly/sof309/controllers/SampleControllerTest.java#L41) kiểm tra hàm xác thực giả lập viết trong chính lớp test. Hai lượt Pass này minh họa JUnit và được tính vào tổng 24, nên tổng đó cần được diễn giải là 22 ca thuộc hai lớp servlet và 2 ca mẫu. | Tách nhóm mẫu khỏi số liệu nghiệm thu hoặc thay bằng ca kiểm tra hành vi của servlet thật. Đối chiếu lại tên lớp trong báo cáo Maven. |
| Trung bình | [DangKyServletTest.java](../../src/test/java/com/poly/sof309/controllers/DangKyServletTest.java#L179) dùng `assertThrows()` cho request `null` của tiện ích lấy IP. Trường hợp này chỉ xác minh lỗi đầu vào của tiện ích. | Khi có quy tắc nghiệp vụ thực sự ném ngoại lệ, kiểm thử đúng kiểu ngoại lệ và thông tin lỗi liên quan. |
| Thấp | [CrudPage.java](../../src/test/java/com/poly/sof309/ui/pages/CrudPage.java#L59) chờ sản phẩm bằng `waitForProduct()` rồi truy vấn lại danh sách để lấy thẻ. | Dùng một lần chờ trả về thẻ khớp tên. Kiểm chứng lại luồng thêm và xóa sản phẩm, gồm danh sách có nhiều sản phẩm. |

## 3. Điểm giữ lại

- Page Object tập trung locator và điều kiện chờ. Các lớp test trình bày luồng và kết quả mong đợi.
- DataProvider truyền vai trò và URL đích. Mật khẩu được đọc bên trong test nên không đi vào danh sách tham số TestNG.
- Listener tạo tên ảnh riêng theo ca, và thư mục ảnh được loại khỏi Git. Việc xem xét log và ảnh trước khi chia sẻ vẫn thuộc bước chuẩn bị minh chứng.

## 4. Trạng thái

Đây là kết quả đọc mã và đối chiếu các báo cáo đã có. Các đề xuất trên đang ở trạng thái chờ triển khai. Lần chạy TestNG chuẩn đã lưu có **6 Pass, 0 Fail, 0 Skip**.
