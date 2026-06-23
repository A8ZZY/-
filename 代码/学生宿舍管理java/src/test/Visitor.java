package test;
public class Visitor {
    private int id;
    private String name;
    private String phone;
    private String visitDorm;
    private String visitTime;
    private String reason;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}
    public String getVisitDorm() {return visitDorm;}
    public void setVisitDorm(String visitDorm) {this.visitDorm = visitDorm;}
    public String getVisitTime() {return visitTime;}
    public void setVisitTime(String visitTime) {this.visitTime = visitTime;}
    public String getReason() {return reason;}
    public void setReason(String reason) {this.reason = reason;}

    // 新增Java标准程序入口main方法
    public static void main(String[] args) {
        // 测试：创建Visitor对象并赋值、打印验证
        Visitor visitor = new Visitor();
        visitor.setId(1001);
        visitor.setName("张三");
        visitor.setPhone("15504393009");
        visitor.setVisitDorm("3栋205室");
        visitor.setVisitTime("2025-05-20 14:30");
        visitor.setReason("探望同学");

        // 打印访客信息，验证类功能正常
        System.out.println("访客ID：" + visitor.getId());
        System.out.println("访客姓名：" + visitor.getName());
        System.out.println("联系电话：" + visitor.getPhone());
        System.out.println("访问宿舍：" + visitor.getVisitDorm());
        System.out.println("访问时间：" + visitor.getVisitTime());
        System.out.println("访问原因：" + visitor.getReason());
    }
}