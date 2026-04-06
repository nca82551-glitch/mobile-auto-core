# Mobile Automation Core - Hướng dẫn cài đặt và sử dụng

Đây là một framework tự động hóa Android được thiết kế để chạy trực tiếp trên thiết bị, không yêu cầu quyền root. Nó cho phép ghi lại các thao tác người dùng, tự học các tương tác UI và thực thi các quy trình làm việc tự động.

## Yêu cầu hệ thống

*   Android Studio (phiên bản mới nhất được khuyến nghị)
*   Thiết bị Android chạy Android 7.0 (API 24) trở lên
*   Kết nối internet (để tải xuống các thư viện Gradle)

## Cài đặt dự án

1.  **Clone hoặc tải xuống dự án:**

    Nếu bạn đang sử dụng Git, hãy clone kho lưu trữ:
    ```bash
    git clone <URL_CỦA_KHO_LƯU_TRỮ>
    ```
    Hoặc tải xuống tệp ZIP của dự án và giải nén.

2.  **Mở dự án trong Android Studio:**

    *   Mở Android Studio.
    *   Chọn `File` > `Open` và điều hướng đến thư mục `mobile_automation_core` đã giải nén.
    *   Android Studio sẽ tự động đồng bộ hóa dự án và tải xuống các phụ thuộc cần thiết.

3.  **Xây dựng và chạy ứng dụng:**

    *   Kết nối thiết bị Android của bạn với máy tính hoặc khởi động một trình giả lập.
    *   Trong Android Studio, chọn thiết bị của bạn từ menu thả xuống thiết bị.
    *   Nhấp vào nút `Run` (biểu tượng mũi tên màu xanh lá cây) để xây dựng và cài đặt ứng dụng lên thiết bị của bạn.

## Kích hoạt dịch vụ hỗ trợ (Accessibility Service)

Để framework hoạt động, bạn cần kích hoạt Dịch vụ hỗ trợ của ứng dụng:

1.  Trên thiết bị Android của bạn, đi tới `Settings` (Cài đặt).
2.  Tìm kiếm `Accessibility` (Hỗ trợ tiếp cận) hoặc `Accessibility services` (Dịch vụ hỗ trợ tiếp cận).
3.  Tìm `Mobile Automation Core` trong danh sách các dịch vụ đã cài đặt.
4.  Bật dịch vụ này. Bạn có thể nhận được cảnh báo về quyền riêng tư; hãy chấp nhận để tiếp tục.

## Sử dụng ứng dụng

Sau khi cài đặt và kích hoạt dịch vụ hỗ trợ, bạn có thể mở ứng dụng `Mobile Automation Core` trên thiết bị của mình:

*   **Bật/Tắt dịch vụ hỗ trợ:** Sử dụng công tắc trên màn hình chính để kiểm tra trạng thái của dịch vụ hỗ trợ. Nếu chưa bật, ứng dụng sẽ hướng dẫn bạn đến cài đặt.
*   **Chế độ ghi lại:** Bật công tắc `Bật chế độ ghi lại` để bắt đầu ghi lại các thao tác của bạn trên màn hình. Mọi cú chạm, cử chỉ và chuyển đổi màn hình sẽ được ghi lại.
*   **Dừng ghi lại:** Tắt công tắc `Bật chế độ ghi lại` để dừng ghi và tạo một workflow tự động từ các thao tác đã ghi.
*   **Bắt đầu/Dừng tự động hóa:** Sau khi có workflow, bạn có thể sử dụng các nút `Bắt đầu tự động hóa` và `Dừng tự động hóa` để thực thi hoặc dừng các tác vụ tự động.

## Ví dụ Workflow

Khi bạn dừng ghi lại, một workflow JSON sẽ được tạo. Ví dụ:

```json
{
    "workflow":"recorded_workflow_1678886400000",
    "steps":[
        {"action":"click","resourceId":"com.example.app:id/button_login","text":"Đăng nhập","delay":120,"bounds":"[100,200][300,250]"},
        {"action":"wait_ui_change","delay":500},
        {"action":"detect_text","value":"START"},
        {"action":"tap_detected"}
    ]
}
```

Workflow này sau đó có thể được tải và thực thi bởi `AutomationEngine`.
