package test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	private static final String URL = "jdbc:mysql://127.0.0.1:3306/dormitory?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";
    private static final String USER = "密码";
    private static final String PASSWORD = "123456."; // 改成你自己的MySQL密码

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // 新增程序入口main方法，用于测试数据库连接
    public static void main(String[] args) {
        // 获取数据库连接
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("数据库连接成功！");
            // 使用完成后关闭连接
            close(conn);
            System.out.println("数据库连接已关闭！");
        } else {
            System.out.println("数据库连接失败！");
        }
    }
}