import java.util.regex.Pattern;

public class PasswordValidator {

  
    public static boolean validate_password(String pwd) {
        
        //Checks Password Length is equal or more than 8 characters
        if (pwd == null || pwd.length() <= 8) {
            return false;
        }
        //Checks Password Contains at least one Digit
        Pattern digitPattern = Pattern.compile("[0-9]");
        if (!digitPattern.matcher(pwd).find()) {
            return false;
        }
        //Checks Password Contains at least one Special Character
        Pattern specialCharPattern = Pattern.compile("[!@#$%^&*(),.?\":{}|<>]");
        if (!specialCharPattern.matcher(pwd).find()) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        
        String[] passwords = {"abc", "123456", "Pass@123", "Admin"};

        System.out.println("--- Password Strength Report ---");

        
        for (String pwd : passwords) {

            if (validate_password(pwd)) {
                System.out.println("Password: " + pwd + " -> PASS");
            } else {
                System.out.println("Password: " + pwd + " -> FAIL");
            }
        }
        
        System.out.println("--------------------------------");
    }
}