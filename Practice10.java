import java.util.Scanner;

public class Practice10 {
    private static final int MAX_USERS = 15;
    private static String[] usernames = new String[MAX_USERS];
    private static String[] passwords = new String[MAX_USERS];
    private static int userCount = 0;

    private static String[] bannedPasswords = {"admin", "pass", "password", "qwerty", "ytrewq"};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("\n--- Меню ---");
                System.out.println("1 - Реєстрація нового користувача");
                System.out.println("2 - Видалення користувача за ім'ям");
                System.out.println("3 - Виконання дії від користувача (Автентифікація)");
                System.out.println("0 - Вихід");
                System.out.print("Оберіть дію: ");

                String choice = scanner.nextLine();
                if (choice.equals("0")) break;

                switch (choice) {
                    case "1":
                        registerUser(scanner);
                        break;
                    case "2":
                        deleteUser(scanner);
                        break;
                    case "3":
                        authenticateUser(scanner);
                        break;
                    default:
                        System.out.println("Невірний вибір. Спробуйте ще раз.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println("Помилка стану системи: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void registerUser(Scanner scanner) {
        if (userCount >= MAX_USERS) {
            throw new IllegalStateException("більше користувачів не можна додати.");
        }

        System.out.print("Введіть ім'я користувача: ");
        String username = scanner.nextLine();
        validateUsername(username);

        System.out.print("Введіть пароль: ");
        String password = scanner.nextLine();
        validatePassword(password);

        for (int i = 0; i < MAX_USERS; i++) {
            if (usernames[i] == null) {
                usernames[i] = username;
                passwords[i] = password;
                userCount++;
                System.out.println("Користувача успішно зареєстровано.");
                return;
            }
        }
    }

    private static void deleteUser(Scanner scanner) {
        System.out.print("Введіть ім'я користувача для видалення: ");
        String username = scanner.nextLine();

        for (int i = 0; i < MAX_USERS; i++) {
            if (usernames[i] != null && usernames[i].equals(username)) {
                usernames[i] = null;
                passwords[i] = null;
                userCount--;
                System.out.println("Користувача видалено успішно.");
                return;
            }
        }
        System.out.println("Такого користувача немає.");
    }

    private static void authenticateUser(Scanner scanner) {
        System.out.print("Введіть ім'я користувача: ");
        String username = scanner.nextLine();
        System.out.print("Введіть пароль: ");
        String password = scanner.nextLine();

        for (int i = 0; i < MAX_USERS; i++) {
            if (usernames[i] != null && usernames[i].equals(username)) {
                if (passwords[i].equals(password)) {
                    System.out.println("користувача було автентифіковано.");
                    return;
                }
                break;
            }
        }
        System.out.println("ім'я користувача та пароль не відповідають тим, які було вказано при реєстрації.");
    }

    private static void validateUsername(String username) {
        if (username == null || username.length() < 5) {
            throw new IllegalArgumentException("Ім'я має складатись не менше ніж з 5 символів.");
        }
        if (containsSpace(username)) {
            throw new IllegalArgumentException("Ім'я не має мати пробілів.");
        }
        for (int i = 0; i < MAX_USERS; i++) {
            if (usernames[i] != null && usernames[i].equals(username)) {
                throw new IllegalArgumentException("Користувач з таким ім'ям вже існує.");
            }
        }
    }

    private static void validatePassword(String password) {
        if (password == null || password.length() < 10) {
            throw new IllegalArgumentException("Довжина паролю має бути не менше 10 символів.");
        }
        if (containsSpace(password)) {
            throw new IllegalArgumentException("Пароль не має містити пробілів.");
        }

        int digitCount = 0;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (isLatin(ch)) {
                //OK
            } else if (Character.isDigit(ch)) {
                digitCount++;
            } else if (isSpecialChar(ch)) {
                hasSpecial = true;
            } else {
                throw new IllegalArgumentException("Пароль має складатися виключно з латинських символів, спеціальних символів, символів чисел.");
            }
        }

        if (digitCount < 3) {
            throw new IllegalArgumentException("Пароль має мати хоча б 3 цифри.");
        }
        if (!hasSpecial) {
            throw new IllegalArgumentException("Пароль має містити хоча б 1 спеціальний символ.");
        }

        for (String banned : bannedPasswords) {
            if (containsIgnoreCase(password, banned)) {
                throw new IllegalArgumentException("Пароль не може містити такі слова, як - admin, pass, password, qwerty, ytrewq.");
            }
        }
    }

    private static boolean containsSpace(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') return true;
        }
        return false;
    }

    private static boolean isLatin(char ch) {
        return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
    }

    private static boolean isSpecialChar(char ch) {
        String specials = "!@#$%^&*()_+-=[]{}|;:',.<>?/~`\"\\";
        for (int i = 0; i < specials.length(); i++) {
            if (specials.charAt(i) == ch) return true;
        }
        return false;
    }

    private static boolean containsIgnoreCase(String source, String target) {
        if (source == null || target == null) return false;
        int tLen = target.length();
        int sLen = source.length();
        if (tLen == 0) return true;
        if (sLen < tLen) return false;

        for (int i = 0; i <= sLen - tLen; i++) {
            boolean match = true;
            for (int j = 0; j < tLen; j++) {
                char sChar = Character.toLowerCase(source.charAt(i + j));
                char tChar = Character.toLowerCase(target.charAt(j));
                if (sChar != tChar) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }
        return false;
    }
}