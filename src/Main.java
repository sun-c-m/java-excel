import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.HorizontalAlignment;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        HSSFWorkbook workbook = new HSSFWorkbook();//创建工作簿
        HSSFSheet sheet = workbook.createSheet("学生成绩");//sheet表名为“学生成绩”

        HSSFRow row = sheet.createRow(0);//创建第一行
        row.createCell(0).setCellValue("姓名");//在第一个单元格插入"姓名"
        row.createCell(1).setCellValue("科目");
        row.createCell(2).setCellValue("分数");
        //设置单元格样式：居中
        HSSFCellStyle centerStyle = workbook.createCellStyle();
        centerStyle.setAlignment(HorizontalAlignment.CENTER);
        //循环
        for (int i = 0; i < 3; i++) {
            row.getCell(i).setCellStyle(centerStyle);
        }
        //单个数据写入excel
        /*HSSFRow row1= sheet.createRow(1);
        row1.createCell(0).setCellValue("刘荣坤");
        row1.createCell(1).setCellValue("c语言");
        row1.createCell(2).setCellValue("92");

        HSSFRow row2= sheet.createRow(2);
        row2.createCell(0).setCellValue("孙成孟");
        row2.createCell(1).setCellValue("java编程");
        row2.createCell(2).setCellValue("90");*/
        //采用一维数组来插入数据
//       // 一维数组
//        String names[]={"刘荣昆","孙成孟"};//黄线c代表语言风格
//        String subject[]={"C语言","java编程"};
//        int score[]={92,90};
//        //一维数组循环
//        for(int i=0;i< names.length;i++){
//            HSSFRow row1  = sheet.createRow(i+1);
//            row1.createCell(0).setCellValue(names[i]);
//            row1.createCell(1).setCellValue(subject[i]);
//            row1.createCell(2).setCellValue(score[i]);
        //二维数组
        String[][] StudentData = {
                {"刘荣昆", "c语言", "90"},
                {"孙成孟", "java编程", "92"}
        };
//        //二维数组循环
//        for (int i = 0; i < StudentData.length; i++) {
//            HSSFRow row1  = sheet.createRow(i+1);
//            for (int j = 0; j < StudentData[i].length; j++) {
//                row1.createCell(j).setCellValue(StudentData[i][j]);
//            }
//        }
        //函数调用写入数据
//        writeStudentInfo("孙成孟","java",92,
//                1,sheet);
        //       writeStudentInfo1(StudentData,sheet);
//        ScoreTable scoreTable = new ScoreTable();
//        scoreTable.setStuId(11111);
//        scoreTable.setStuName("刘星宇");
//        scoreTable.setMajor("信息与计算科学");
//        scoreTable.setSubject("c语言");
//        scoreTable.setScore(90);
//
//        ScoreTable scoreTable1 = new ScoreTable();
//        scoreTable1.setStuId(22222);
//        scoreTable1.setStuName("孙成孟");
//        scoreTable1.setMajor("信息与计算科学");
//        scoreTable1.setSubject("java");
//        scoreTable1.setScore(91);
//
//        ScoreTable scoreTable2 = new ScoreTable();
//        scoreTable2.setStuId(33333);
//        scoreTable2.setStuName("刘荣昆");
//        scoreTable2.setMajor("信息与计算科学");
//        scoreTable2.setSubject("人工智能");
//        scoreTable2.setScore(92);
//集合，装了scoreTable与scoreTable1
//        List<ScoreTable> scoreTableList = new ArrayList<>();
//        scoreTableList.add(scoreTable);
//        scoreTableList.add(scoreTable1);
//        scoreTableList.add(scoreTable2);
        List<ScoreTable> scoreTableList =GetScoreFromDateBase.getScoreFromDateBase();


        writeStudentInfo(scoreTableList, sheet);
        //输出数据到表格
        OutputStream out = new FileOutputStream("D://student.xls");
        workbook.write(out);
        out.close();
        workbook.close();
    }

    static void writeStudentInfo(List<ScoreTable> scoreTableList, HSSFSheet sheet) {
        for (int i = 0; i < scoreTableList.size(); i++) {
            HSSFRow row = sheet.createRow(i+1);

            row.createCell(0).setCellValue(scoreTableList.get(i).getStuId());
            row.createCell(1).setCellValue(scoreTableList.get(i).getStuName());
            row.createCell(2).setCellValue(scoreTableList.get(i).getMajor());
            row.createCell(2).setCellValue(scoreTableList.get(i).getSubject());
            row.createCell(2).setCellValue(scoreTableList.get(i).getScore());
        }
    }
}

