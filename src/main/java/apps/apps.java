package apps;

public class apps {

    public static String validate(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "Login Successful";
        }
        return "Login Failed";
    }

    public static void main(String[] args) {
        String result = validate("admin", "admin123");
        System.out.println(result);
    }
}