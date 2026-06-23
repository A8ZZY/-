package test;
public class Checkin {
    private int id;
    private String studentId;
    private String dormNum;
    private String checkinTime;
    private String status;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getStudentId() {return studentId;}
    public void setStudentId(String studentId) {this.studentId = studentId;}
    public String getDormNum() {return dormNum;}
    public void setDormNum(String dormNum) {this.dormNum = dormNum;}
    public String getCheckinTime() {return checkinTime;}
    public void setCheckinTime(String checkinTime) {this.checkinTime = checkinTime;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}

    // 新增Java程序标准主入口方法
    public static void main(String[] args) {
        // 简单测试：创建Checkin对象并赋值、打印验证
        Checkin checkin = new Checkin();
        checkin.setId(1);
        checkin.setStudentId("2024001");
        checkin.setDormNum("3-502");
        checkin.setCheckinTime("2024-09-01 08:30:00");
        checkin.setStatus("已入住");
        
        // 控制台输出验证
        System.out.println("学生ID：" + checkin.getStudentId());
        System.out.println("宿舍号：" + checkin.getDormNum());
        System.out.println("入住状态：" + checkin.getStatus());
    }
}