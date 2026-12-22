import java.util.Arrays;
import java.util.List;

public class PasswordValidator {

    public static class WeakPasswordException extends RuntimeException{

        public WeakPasswordException(String message) {
        super(message);
        }
    }

    public static void validate(String password) {

        if (password == null) throw new WeakPasswordException("Пароль не может быть null");


        if (password.length() < 8) throw new WeakPasswordException("Введите пароль, который будет длиннее. Пароль должен быть не короче 8 символов");

        char[] psd = password.toCharArray();

        boolean count1 = false;
        boolean count2 = false;

        for (int i = 0; i < psd.length; i++) {
            if (Character.isDigit(psd[i])) {
                count1 = true;
            }

            if (Character.isUpperCase(psd[i])) {
                count2 = true;
            }
        }

        if (count1 == false) throw new WeakPasswordException("Введите пароль, который будет содержать хотя бы 1 цифру");


        if (count2 == false) throw new WeakPasswordException("Введите пароль, который будет содержать хотя бы 1 заглавную букву");


    }

    public static void main(String[] args) throws WeakPasswordException {

        List<String> passwords = Arrays.asList(
                "StrongPass1",    // 1. Валидный (>= 8 символов, есть цифра и заглавная) -> ПРИНЯТ
                null,             // 2. null -> WeakPasswordException
                "Ab123",          // 3. Короче 8 символов -> WeakPasswordException
                "NoDigitsHere",   // 4. Нет цифр -> WeakPasswordException
                "nouppercase123"  // 5. Нет заглавных букв -> WeakPasswordException
        );

        for (String pwd : passwords) {
            try {
                validate(pwd);
                System.out.println("Пароль '" + pwd + "' -> ПРИНЯТ");
            } catch (WeakPasswordException e) {
                System.out.println("Пароль '" + pwd + "' -> ОТКЛОНЁН: " + e.getMessage());
            }
        }

    }
}
