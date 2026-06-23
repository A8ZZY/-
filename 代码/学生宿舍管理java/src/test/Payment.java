package test;
public class Payment {
    private int id;
    private String studentId;
    private String type;
    private double money;
    private String payTime;
    private String status;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getStudentId() {return studentId;}
    public void setStudentId(String studentId) {this.studentId = studentId;}
    public String getType() {return type;}
    public void setType(String type) {this.type = type;}
    public double getMoney() {return money;}
    public void setMoney(double money) {this.money = money;}
    public String getPayTime() {return payTime;}
    public void setPayTime(String payTime) {this.payTime = payTime;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}

    // 新增程序入口主方法，解决运行报错问题
    public static void main(String[] args) {
        // 测试：实例化Payment对象并赋值，验证类功能正常
        Payment payment = new Payment();
        payment.setId(1);
        payment.setStudentId("S2024001");
        payment.setType("学费");
        payment.setMoney(5000.0);
        payment.setPayTime("2026-06-01 11:03:00");
        payment.setStatus("已支付");

        // 打印测试数据，确认代码可正常运行
        System.out.println("缴费ID：" + payment.getId());
        System.out.println("学生ID：" + payment.getStudentId());
        System.out.println("缴费类型：" + payment.getType());
        System.out.println("缴费金额：" + payment.getMoney());
        System.out.println("缴费时间：" + payment.getPayTime());
        System.out.println("缴费状态：" + payment.getStatus());
    }
}