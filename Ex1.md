Đoạn code vi phạm nằm ở hàm khởi tạo (Constructor) của lớp RechargeService:

Java

public RechargeService() {
// Lỗi: Tự khởi tạo thủ công (Hard-code dependency)
this.gateway = new InternalPaymentGateway();
}
2. Giải thích lý do làm mất tính linh hoạt
   Việc tự khởi tạo đối tượng bằng từ khóa new ngay bên trong class tạo ra các hệ lụy sau:

A. Phụ thuộc chặt chẽ (Tight Coupling)
Lớp RechargeService bây giờ không chỉ phụ thuộc vào interface PaymentGateway mà còn phụ thuộc trực tiếp vào một lớp thực thi cụ thể là InternalPaymentGateway. Nếu sau này bạn muốn thay đổi sang MomoPaymentGateway hoặc ZaloPayGateway, bạn buộc phải mở mã nguồn của class RechargeService ra để sửa lại.

B. Vi phạm nguyên lý Open/Closed (SOLID)
Nguyên lý này phát biểu rằng: "Một thực thể phần mềm nên mở để mở rộng, nhưng đóng để sửa đổi".
Với cách viết cũ, mỗi khi hệ thống thêm một cổng thanh toán mới, bạn lại phải sửa code cũ. Điều này dễ dẫn đến lỗi phát sinh (regression bugs) trong các tính năng hiện hữu.

C. Khó khăn trong việc Kiểm thử (Unit Testing)
Khi viết Unit Test cho RechargeService, bạn sẽ không thể "thay thế" (mock) đối tượng gateway bằng một bản giả lập. Do InternalPaymentGateway bị hard-code bên trong, bài test sẽ luôn gọi đến logic thực tế của cổng thanh toán đó (có thể yêu cầu kết nối mạng hoặc database), khiến việc kiểm thử không còn độc lập và chính xác.

D. Mất quyền kiểm soát (Vi phạm IoC)
Thay vì để một "người quản lý" (IoC Container như Spring) quyết định xem lúc nào dùng cổng thanh toán nào, thì RechargeService lại đang tự giành lấy quyền đó. Điều này đi ngược lại với triết lý Inversion of Control — nơi mà đối tượng không nên tự đi tìm hay tự tạo ra các phụ thuộc của nó.


.

💡 Giải pháp khắc phục (Dependency Injection)
Để sửa lỗi này, chúng ta nên sử dụng kỹ thuật Constructor Injection. Thay vì tự tạo, hãy yêu cầu đối tượng đó được truyền từ bên ngoài vào:

Java

public class RechargeService {
private PaymentGateway gateway;

    // Thay vì tự tạo, chúng ta "nhận" gateway từ bên ngoài truyền vào
    public RechargeService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void processRecharge(String username, double amount) {
        gateway.pay(amount);
        System.out.println("Nạp " + amount + " cho " + username);
    }
}
Lợi ích: Bây giờ RechargeService hoàn toàn linh hoạt. Bạn có thể truyền bất kỳ class nào thực thi PaymentGateway (Momo, ZaloPay, ViettelPay...) vào mà không cần thay đổi một dòng code nào trong lớp này.