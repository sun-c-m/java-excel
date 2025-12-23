public class Test2 {
    public static void main(String[] args) {
        Student s1 = new Student();
//        s1.no="2300710329";
//        s1.name="刘荣昆";
//        s1.password="123456";
//        s1.phone="123123123";
        s1.setNo("2300710329");
        System.out.println(s1.getNo());
    }
}
    class Student{
        private String no;

        public void setNo(String no) {
            if(no.length()<10){return;}
            this.no = no;
        }
        public String getNo() {
            return no;
        }
        private String name;
        private String password;
        private String phone;
        private String email;
    }

