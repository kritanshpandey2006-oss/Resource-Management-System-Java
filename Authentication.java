public class Authentication {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "12345";

    public static boolean login(String user, String pass) {
        return USERNAME.equals(user) &&
               PASSWORD.equals(pass);
    }
}