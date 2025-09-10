# TestProject

Dự án Java chứa lời giải cho **10 bài tập thuật toán cơ bản** và **các bộ kiểm thử JUnit** tương ứng.

## 📂 Cấu trúc thư mục

- `src/main/Main.java`  
  Chứa toàn bộ lời giải cho **Bài 1 → Bài 10**:
  1. Giải phương trình bậc 2  
  2. Tìm kiếm tuyến tính (Linear Search)  
  3. Sắp xếp chọn (Selection Sort)  
  4. Trộn 2 mảng đã sắp xếp  
  5. Tính số ngày giữa 2 ngày trong năm  
  6. Tính tổng phần tử trong mảng  
  7. Tìm ước số chung lớn nhất (GCD)  
  8. Kiểm tra số nguyên tố  
  9. Tính số Fibonacci bằng mảng  
  10. Đếm số lần xuất hiện của một chuỗi con (substring)  

- `src/test/`  
  Chứa các **JUnit test case** cho từng bài, nhằm đảm bảo độ phủ 100% các luồng điều khiển.  

## 🚀 Cách chạy

1. Mở Eclipse → Import project **TestProject**.  
2. Đảm bảo đã cài **JUnit 4 hoặc 5** (có sẵn trong Eclipse).  
3. Để chạy chương trình:
   - Chạy `Main.java` để kiểm thử thủ công (có thể thêm hàm `main` demo).  
   - Chuột phải vào một file test, chọn **Run As → JUnit Test** để chạy kiểm thử tự động.  

## ⚡ Yêu cầu

- JDK 8 trở lên  
- Eclipse IDE (hoặc IntelliJ/VS Code)  
- JUnit 4 hoặc JUnit 5  

## 📝 Lưu ý

- File `.gitignore` đã được cấu hình để **không push** các file của IDE (như `.classpath`, `.project`, `bin/`, `.settings/`…), chỉ giữ lại **mã nguồn và test**.  
- Dùng JUnit để kiểm thử giúp đảm bảo tính đúng đắn và bao phủ toàn bộ các nhánh chương trình.  
