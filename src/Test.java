public class Test {
    public static void main(String[] args) {
        boolean result=login("admin","123456");
        if(result){
            System.out.println("登陆成功");
        }
        else{
            System.out.println("密码不正确，请重新登录");
        }
    }
   static boolean login(String username,String password){
     if(username.equals("admin")&&password.equals("123456")){
         return true;
     }
      return false;
    }
}
