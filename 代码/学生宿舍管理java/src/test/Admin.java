package test;
public class Admin {
    private int id;
    private String username;
    private String password;
    private String name;

    public Admin(){}

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    // 新增标准程序入口main方法，解决"找不到主方法"的报错
    public static void main(String[] args) {
        // 简单测试：创建Admin对象并验证类功能
        Admin admin = new Admin();
        admin.setId(1001);
        admin.setUsername("admin_root");
        admin.setPassword("admin@123");
        admin.setName("系统管理员");
        
        // 打印输出，确认程序正常运行
        System.out.println("管理员信息：");
        System.out.println("ID：" + admin.getId());
        System.out.println("用户名：" + admin.getUsername());
        System.out.println("姓名：" + admin.getName());
    }
}