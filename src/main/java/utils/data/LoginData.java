package utils.data;

public class LoginData {
    private String validEmail;
    private String invalidEmail;
    private String password;
    private String userNameText;
    private String incorrectLoginMessage;
    private String forgotPasswordMessage;
    private String signInText;

    public String getInvalidEmail() {
        return invalidEmail;
    }

    public String getValidEmail() {
        return validEmail;
    }

    public String getUserNameText() {
        return userNameText;
    }

    public String getForgotPasswordMessage() {
        return forgotPasswordMessage;
    }

    public String getIncorrectLoginMessage() {
        return incorrectLoginMessage;
    }

    public String getSignInText() {
        return signInText;
    }

    public String getPassword() {
        return password;
    }
}
