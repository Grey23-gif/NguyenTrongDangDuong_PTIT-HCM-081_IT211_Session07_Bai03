# Phân tích bài toán bảo mật động bằng Custom Annotation

## 1. Input / Output

### Input
Các method giao dịch nhận:
- amount
- toUser
- otp

Ví dụ:

```java
withdraw(double amount, String otp)

transfer(String toUser, double amount, String otp)
---
Output

Nếu OTP hợp lệ:

thực hiện giao dịch thành công

Nếu OTP:

null
rỗng
sai

=> phải chặn giao dịch ngay lập tức bằng Exception.

2. Vấn đề của cách làm cũ

Logic:

if (!verifyOtp(otp))

bị copy-paste ở nhiều method.

Gây ra:

Code Duplication
Code Tangling
Khó bảo trì
Dễ quên validate ở transaction mới
3. Vì sao Custom Annotation tối ưu hơn Pointcut theo tên hàm?
   Cách cũ

Ví dụ:

execution(* *withdraw(..))
execution(* *transfer(..))

hoặc:

execution(* *sensitive*(..))

Vấn đề:

phụ thuộc tên method
đổi tên method là hỏng rule
khó mở rộng
không thể hiện rõ business rule
Cách dùng Custom Annotation

Ví dụ:

@RequiresOTP
public String withdraw(...)

Ưu điểm:

đánh dấu trực tiếp nghiệp vụ cần bảo mật
rõ ràng, dễ đọc
không phụ thuộc tên method
thêm transaction mới chỉ cần gắn annotation
giảm nguy cơ quên validate OTP
4. Kết luận

Custom Annotation + AOP giúp:

tách logic bảo mật khỏi business logic
tăng khả năng mở rộng
code sạch hơn
bảo trì dễ hơn
tuân thủ nguyên tắc Separation of Concerns.