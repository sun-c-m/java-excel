import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GetScoreFromDateBase {
    //定义一个方法
    static List<ScoreTable> getScoreFromDateBase(){
        //从数据库获取数据
        String url="jdbc:mysql://175.178.39.68:3306/lq19b";
        String username="root";
        String password="GuetLq19Ban666!&";
        String sql="select * from score_table";
        Statement stmt=null;
        //创建一个容器
        List<ScoreTable> scoreTables=new ArrayList<ScoreTable>();
        try {
            Connection conn= DriverManager.getConnection(url,username,password);
        System.out.println("连接情况"+conn);
        stmt=conn.createStatement();
        ResultSet rs=stmt.executeQuery(sql);
//        rs.next();
//        System.out.println(rs.getString(2));
            while(rs.next()){
                ScoreTable scoreTable=new ScoreTable();
                scoreTable.setStuId(rs.getInt("id"));
                scoreTable.setStuName(rs.getString("name"));
                scoreTable.setMajor(rs.getString("major"));
                scoreTable.setSubject(rs.getString("sub"));
                scoreTable.setScore(rs.getInt("score"));
                scoreTables.add(scoreTable);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return scoreTables;
    }
    public static void main(String[] args) throws SQLException {
        System.out.println(getScoreFromDateBase().get(0).getStuName());
    }
}
