package test;
public class CheckDorm {
    private int id;
    private String dormNum;
    private String checkTime;
    private String status;
    private String remark;

    // 新增：Java 程序标准入口主方法
    public static void main(String[] args) {
        // 可选：简单测试代码，验证类功能正常
        CheckDorm checkDorm = new CheckDorm();
        checkDorm.setId(1);
        checkDorm.setDormNum("405");
        checkDorm.setCheckTime("2026-06-01 21:00");
        checkDorm.setStatus("合格");
        checkDorm.setRemark("宿舍卫生良好");
        
        // 打印验证
        System.out.println("宿舍检查信息：宿舍号=" + checkDorm.getDormNum() + "，检查状态=" + checkDorm.getStatus());
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getDormNum() {return dormNum;}
    public void setDormNum(String dormNum) {this.dormNum = dormNum;}
    public String getCheckTime() {return checkTime;}
    public void setCheckTime(String checkTime) {this.checkTime = checkTime;}
    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
    public String getRemark() {return remark;}
    public void setRemark(String remark) {this.remark = remark;}
}