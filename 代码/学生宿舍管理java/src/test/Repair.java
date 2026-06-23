package test;
public class Repair {
    private int id;
    private String studentId;
    private String dormNum;
    private String content;
    private String status;
    private String createTime;

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getStudentId() {return studentId;}
    public void setStudentId(String studentId) {this.studentId = studentId;}
    public String getDormNum() {return dormNum;}
    public void setDormNum(String dormNum) {this.dormNum = dormNum;}
    public String getContent() {return content;}
    public void setContent(String content) {this.content = content;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
    public String getCreateTime() {return createTime;}
    public void setCreateTime(String createTime) {this.createTime = createTime;}

    // 新增Java程序标准入口main方法
    public static void main(String[] args) {
        // 简单测试：创建Repair对象并赋值、打印，验证运行正常
        Repair repair = new Repair();
        repair.setId(1);
        repair.setStudentId("250315");
        repair.setDormNum("3-502");
        repair.setContent("水龙头损坏");
        repair.setStatus("待维修");
        repair.setCreateTime("2026-06-01 11:03:00");

        // 打印报修信息
        System.out.println("===== 报修信息详情 =====");
        System.out.println("报修ID：" + repair.getId());
        System.out.println("学生学号：" + repair.getStudentId());
        System.out.println("宿舍号码：" + repair.getDormNum());
        System.out.println("报修内容：" + repair.getContent());
        System.out.println("报修状态：" + repair.getStatus());
        System.out.println("创建时间：" + repair.getCreateTime());
    }
}