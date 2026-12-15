package ss.week3.password;

public class NeverRule implements PasswordRule {
    @Override
    public boolean accepts(String password) {
        return false;
    }

    @Override
    public int minimumLength() {
        return 0;
    }
}