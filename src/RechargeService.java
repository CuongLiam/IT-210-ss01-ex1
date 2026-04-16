
// lỗi

//public class RechargeService {
//    private PaymentGateway gateway;
//
//    public RechargeService() {
//        // Đoạn code vi phạm nằm ở hàm khởi tạo (Constructor) của lớp RechargeService:
//        // Lỗi: Tự khởi tạo thủ công (Hard-code dependency)
//        this.gateway = new InternalPaymentGateway();
//    }
//
//    public void processRecharge(String username, double amount) {
//        gateway.pay(amount);
//        System.out.println("Nạp " + amount + " cho " + username);
//    }
//}

// fix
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