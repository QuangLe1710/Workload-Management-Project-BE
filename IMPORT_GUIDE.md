# 📄 Hướng Dẫn Import Dữ Liệu Workload (Tasks) Bằng Tệp Excel - V1.20032026

Tài liệu này hướng dẫn người dùng cách chuẩn bị và tải lên tệp Excel chứa danh sách công việc (Tasks) vào hệ thống Workload một cách chính xác, đồng thời cảnh báo các rủi ro có thể gây gián đoạn hệ thống.

---

## 1. Quy định chung về Tệp (File)

* **Định dạng hỗ trợ:** Chỉ chấp nhận các tệp Excel có phần mở rộng là **`.xlsx`** hoặc **`.xls`**.
* **Dung lượng tệp:** Khuyến nghị dưới **5MB** (tối đa khoảng 2,000 - 3,000 dòng/file) để đảm bảo hiệu năng, tránh lỗi quá tải (Timeout/Out of Memory). Không upload file trống.
* **Dòng ẩn (Hidden rows):** Hệ thống sẽ **tự động bỏ qua** các dòng bị ẩn trong Excel.

---

## 2. Quy tắc đặt tên File & Sheet (Xác định Dự án)

Hệ thống tự động nhận diện Mã dự án (Project Code) và Tên dự án (Project Name) thông qua cách bạn đặt tên. Vui lòng tuân thủ quy tắc sau:

* **Trường hợp 1: Tệp Excel CHỈ CÓ 1 SHEET duy nhất**
    * Hệ thống sẽ lấy **Tên File Excel** làm thông tin dự án.
    * *Ví dụ:* Đặt tên file là `PRJ001_AlphaSystem.xlsx`.
* **Trường hợp 2: Tệp Excel CÓ NHIỀU SHEET**
    * Hệ thống sẽ lấy **Tên của từng Sheet** làm thông tin dự án tương ứng cho các task nằm trong sheet đó. Tên file gốc lúc này không còn quan trọng.
    * *Ví dụ:* Sheet 1 đặt tên là `PRJ001_AlphaSystem`, Sheet 2 đặt tên là `PRJ002_BetaApp`.

> **Lưu ý:** Tuân thủ đúng format phân cách giữa Mã dự án và Tên dự án theo quy định hiện hành của hệ thống.

---

## 3. Cấu trúc các cột dữ liệu (Headers)

Hệ thống nhận diện các cột dựa trên **tên tiêu đề (Header)**. Bạn có thể thay đổi thứ tự các cột, nhưng **tên cột bắt buộc phải chứa các từ khóa** dưới đây (không phân biệt viết hoa/viết thường):

| Tên Cột (Từ khóa) | Mức độ | Định dạng & Lưu ý |
| :--- | :---: | :--- |
| **Request Number** | 🔴 **Bắt buộc** | Mã công việc/Task ID. **Phải là duy nhất** và không được trùng lặp với các dòng khác trong cùng file tải lên. |
| **GDC PIC** (hoặc **PIC**) | 🔴 **Bắt buộc** | Tên người phụ trách. **Bắt buộc phải chứa Mã Nhân Viên nằm trong dấu ngoặc đơn `()`**.<br/>✅ *Đúng:* `Nguyen Van A(63200123)` hoặc `(63200123)`.<br/>❌ *Sai:* `Nguyen Van A - 63200123`. |
| **End Date** | 🔴 **Bắt buộc** | Ngày hoàn thành công việc. Phải chuẩn định dạng Date (VD: `dd/MM/yyyy` hoặc `yyyy-MM-dd`). Hệ thống **không lưu trữ** các task thiếu ngày kết thúc. |
| **Request Title** (hoặc **Title**) | 🟡 Khuyến nghị | Tiêu đề ngắn gọn của công việc. |
| **Start Date** | 🟡 Khuyến nghị | Ngày bắt đầu công việc. Định dạng Date. |
| **Due Date** | 🟡 Khuyến nghị | Hạn chót (Deadline). Định dạng Date. |
| **Complexity** | ⚪ Tùy chọn | Độ phức tạp của công việc (VD: `C1`, `C2`, `1`, `2`,...). |
| **Req. Type** | ⚪ Tùy chọn | Loại yêu cầu (VD: `Bug`, `Feature`, `Support`). |
| **Short Description** | ⚪ Tùy chọn | Mô tả chi tiết về công việc. |

> 💡 **Mẹo:** Dòng Tiêu đề (Header) sẽ được hệ thống "chốt tọa độ" khi tìm thấy đồng thời 2 cột: **Request Number** và **PIC**. Hãy đảm bảo 2 cột này luôn tồn tại trên cùng 1 dòng.

---

## ⚠️ 4. Các Lưu ý Quan trọng & Hướng dẫn Xử lý Lỗi

Hệ thống được thiết kế thông minh để bảo vệ dữ liệu. Tuy nhiên, người dùng cần lưu ý các vấn đề sau để tránh thao tác sai:

### 🚫 4.1. Lỗi bóc tách Mã Nhân Viên (PIC)
* **Nguyên nhân:** Sử dụng nhiều hơn 1 cặp ngoặc đơn. Ví dụ: `Nguyen Van B (Developer) (63200111)`.
* **Hậu quả:** Hệ thống bóc tách nhầm chữ `Developer` thay vì `63200111`, báo lỗi không tìm thấy nhân viên.
* **Cách khắc phục:** Chỉ giữ lại 1 cặp ngoặc đơn duy nhất chứa mã nhân viên ở cuối. ✅ VD: `Nguyen Van B(63200111)`.

### ✅ 4.2. Xử lý Dòng rác vô hình (Ghost Rows) và Dòng trống
* **Cơ chế hoạt động:** Đôi khi trong quá trình thao tác Excel, người dùng vô tình kẻ bảng (Border) hoặc copy định dạng xuống hàng ngàn dòng trống bên dưới dữ liệu thật. Thay vì báo lỗi hàng loạt, hệ thống được thiết kế thông minh để **tự động lờ đi (bỏ qua) trong im lặng** đối với các dòng trống này (cụ thể là các dòng không chứa cả `Request Number` và `PIC`).
* **Lợi ích:** Người dùng sẽ không bị làm phiền bởi các thông báo lỗi ảo khổng lồ làm rối màn hình.
* **Khuyến nghị:** Việc file chứa hàng ngàn dòng định dạng thừa vẫn sẽ làm tăng dung lượng file và kéo dài thời gian xử lý tải lên. Thói quen tốt nhất vẫn là: bôi đen các dòng thừa bên dưới dữ liệu thật, click chuột phải chọn **Delete** (Xóa hoàn toàn dòng) trước khi lưu file.

### 💡 4.3. Cơ chế "Ghi đè thông minh" (Upsert) và Khóa dữ liệu (Cutoff Date)
* **Tính năng Ghi đè:** Hệ thống hỗ trợ cơ chế nhận diện công việc đã tồn tại dựa trên `Request Number`. Nếu bạn tải lên một `Request Number` đã có sẵn trong hệ thống (cùng thuộc 1 dự án), hệ thống sẽ **KHÔNG tạo ra dữ liệu trùng lặp**, mà sẽ tự động **CẬP NHẬT (Ghi đè)** thông tin mới nhất từ file Excel vào task đó.
* **Điều kiện Khóa dữ liệu (Cutoff Date):** Việc ghi đè này **CHỈ** áp dụng cho các task nằm trong kỳ làm việc hiện tại. Các task thuộc các tháng trước (đã qua ngày chốt công - Cutoff Date) sẽ được hệ thống khóa cứng để bảo vệ dữ liệu báo cáo và không thể cập nhật bằng file Excel.

### ✅ 4.4. Cách xử lý khi Import báo lỗi (Lưu một phần & Re-upload)
Hệ thống xử lý file theo cơ chế **Lưu một phần** kết hợp **Ghi đè thông minh**, giúp việc sửa lỗi cực kỳ nhàn rỗi:
* Nếu bạn tải lên 1 file có 100 dòng (trong đó 99 dòng hợp lệ và 1 dòng bị sai), hệ thống vẫn sẽ **lưu thành công 99 dòng hợp lệ** vào cơ sở dữ liệu và chỉ hiển thị thông báo lỗi cho dòng bị sai.
* **Cách xử lý chuẩn xác nhất:**
    1.  Đọc kỹ thông báo lỗi trên màn hình.
    2.  Mở lại file Excel gốc, tìm đến đúng dòng bị lỗi và sửa lại.
    3.  **Lưu và Upload lại nguyên cả file Excel đó** (Bạn **KHÔNG CẦN** xóa 99 dòng đã import thành công trước đó).
    4.  Hệ thống sẽ tự động cập nhật lại dòng dữ liệu bạn vừa sửa, đồng thời bỏ qua các dòng đã tồn tại hợp lệ trước đó.

### 📅 4.5. Lưu ý về Định dạng Ngày tháng (Date Format)
* **Nguyên nhân gây lỗi phổ biến:** Hệ thống không thể đọc được ngày tháng nếu người dùng nhập liệu theo dạng Text (Văn bản) chứa các ký tự lạ, hoặc do sự sai lệch chuẩn ngày tháng giữa hệ điều hành máy tính (ví dụ: máy dùng chuẩn Mỹ `MM/dd/yyyy` nhưng gõ tay theo chuẩn Việt Nam `dd/MM/yyyy`).
* **Khuyến nghị định dạng:**
    * Đảm bảo các cột chứa ngày tháng (`End Date`, `Start Date`, `Due Date`) được thiết lập chuẩn **Date** trong Excel.
    * **Cách thiết lập:** Bôi đen cột ngày tháng -> Click chuột phải chọn **Format Cells...** -> Tại tab *Number*, chọn **Date** -> Chọn *Locale (Location)* là **Vietnamese** hoặc **English (U.K.)** để hiển thị chuẩn xác định dạng `dd/MM/yyyy` hoặc `yyyy-MM-dd`.
* **Lưu ý phụ:** * Tuyệt đối không nhập ngày tháng kèm giờ phút (VD: `25/10/2026 14:30`) hoặc các ký tự chữ thừa thãi (VD: `Ngày 25/10/2026`).
    * Chỉ nhập giá trị ngày thuần túy, hệ thống sẽ tự động set thời gian mặc định khi lưu vào cơ sở dữ liệu.