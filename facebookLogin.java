
import java.util.Scanner;

public class facebookLogin {
    public static void main(String[] Arg){
        Scanner sc = new Scanner(System.in);

        String email = "aisha@gmail.com";
        int number = 1234567890;
        int password = 1234;
        boolean loggedIn = false;

        do {
            System.out.println("___________Facebook Login_____________");
            System.out.print("Enter Your Email or Phone number: ");
            String inputData = sc.next();

            System.out.print("Enter your Password: ");
            int inputPassword = sc.nextInt();

            boolean validUser = inputData.equals(email) || inputData.equals(String.valueOf(number));

            if (validUser && password == inputPassword) {
                System.out.println("Login Successfully!");
                System.out.println("________Welcome To Facebook!________");

                System.out.println("User Info");
                System.out.println("Name: Aisha Ijaz");
                System.out.println("Job/Workplace: student");
                System.out.println("Education: IT at Benazir bhutto shaheed university");
                System.out.println("Location: Karachi Pakistan");
                System.out.println("Hobbies: coding, sketching");
                loggedIn = true;

            } else if (!validUser) {
                System.out.println("Invalid Email or Number!");
            } else {
                System.out.println("Invalid Password!");
            }
        }while(!loggedIn);
    }
}
