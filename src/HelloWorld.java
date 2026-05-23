import java.util.Scanner;

public class HelloWorld {

    public static void main(String[] args) {
        System.out.println("Helo World");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter UserName: ");
        String username = sc.nextLine();
        System.out.println("Enter password: ");
        String password = sc.nextLine();
        User objUser = new User(username, password);
        objUser.display();

    }

}