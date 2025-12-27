import java.time.LocalDate;

public class User {
    private final String nickname;          // ник
    private final String login;             // логин
    private final String password;          // пароль
    private final String gender;            // пол
    private final LocalDate lastVisitDate;  // дата последнего посещения
    private final int messageCount;         // количество сообщений

    // Конструктор
    public User(String nickname, String login, String password, String gender,
                LocalDate lastVisitDate, int messageCount) {
        this.nickname = nickname;
        this.login = login;
        this.password = password;
        this.gender = gender;
        this.lastVisitDate = lastVisitDate;
        this.messageCount = messageCount;
    }

    // Метод toString для вывода информации
    @Override
    public String toString() {
        return "Ник: " + nickname +
                ", Логин: " + login +
                ", Пароль: " + password +
                ", Пол: " + gender +
                ", Дата последнего визита: " + lastVisitDate +
                ", Количество сообщений: " + messageCount;
    }

    // Пример использования
    static void main() {
        User user = new User(
                "Pav",
                "pav_login",
                "12345",
                "Мужской",
                LocalDate.of(2025, 12, 26),
                42
        );

        System.out.println(user);
    }
}
