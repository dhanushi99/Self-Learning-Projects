public class User {

    String username;
    String password;

User(String username, String password){
    this.username = username;
    this.password = password;
}
void display(){
    if (username.equals("admin") && password.equals("pass123")){
        System.out.println(" Logged in successfully");
    }else{
        System.out.println("Login Failed");
    }
}
}


