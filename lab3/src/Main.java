// Абстрактный базовый класс "Учащийся"
abstract class Uchashchiyc {
    private final String fullName;
    private final String gender;
    private final int age;

    public Uchashchiyc(String fullName, String gender, int age) {
        this.fullName = fullName;
        this.gender = gender;
        this.age = age;
    }

    public String getFullName() { return fullName; }
    public String getGender() { return gender; }
    public int getAge() { return age; }

    public abstract String uchebnoeZavedenie();

    @Override
    public String toString() {
        // Используем геттеры внутри toString
        return String.format("%s (%s, %d лет)", getFullName(), getGender(), getAge());
    }
}

// Класс "Школьник"
class Shkolnik extends Uchashchiyc {
    private final int classNumber;
    private final char classLetter;

    public Shkolnik(String fullName, String gender, int age, int classNumber, char classLetter) {
        super(fullName, gender, age);
        this.classNumber = classNumber;
        this.classLetter = classLetter;
    }

    public int getClassNumber() { return classNumber; }
    public char getClassLetter() { return classLetter; }

    @Override
    public String uchebnoeZavedenie() { return "Школа"; }

    @Override
    public String toString() {
        return super.toString() + String.format(", класс %d%s", getClassNumber(), getClassLetter());
    }
}

// Класс "Студент"
class Student extends Uchashchiyc {
    private final String faculty;
    private final String specialty;
    private String groupNumber;

    public Student(String fullName, String gender, int age, String faculty, String specialty, String groupNumber) {
        super(fullName, gender, age);
        this.faculty = faculty;
        this.specialty = specialty;
        this.groupNumber = groupNumber;
    }

    public String getFaculty() { return faculty; }
    public String getSpecialty() { return specialty; }
    public String getGroupNumber() { return groupNumber; }
    public void setGroupNumber(String groupNumber) { this.groupNumber = groupNumber; }

    @Override
    public String uchebnoeZavedenie() { return "Университет"; }

    @Override
    public String toString() {
        return super.toString() + String.format(", факультет: %s, спец.: %s, группа: %s",
                getFaculty(), getSpecialty(), getGroupNumber());
    }
}

// Класс "Аспирант"
class Aspirant extends Uchashchiyc {
    private final String researchTopic;
    private final String supervisor;

    public Aspirant(String fullName, String gender, int age, String researchTopic, String supervisor) {
        super(fullName, gender, age);
        this.researchTopic = researchTopic;
        this.supervisor = supervisor;
    }

    public String getResearchTopic() { return researchTopic; }
    public String getSupervisor() { return supervisor; }

    @Override
    public String uchebnoeZavedenie() { return "Аспирантура"; }

    @Override
    public String toString() {
        return super.toString() + String.format(", тема: %s, руководитель: %s",
                getResearchTopic(), getSupervisor());
    }
}

// Пример использования
public class Main {
    public static void main(String[] args) {
        Shkolnik pupil = new Shkolnik("Иванов Иван", "Мужской", 14, 8, 'А');
        Student student = new Student("Петрова Мария", "Женский", 20,
                "Физико-математический", "Прикладная математика", "ФМ-201");
        Aspirant aspirant = new Aspirant("Сидоров Алексей", "Мужской", 27,
                "Машинное обучение", "д.т.н. Смирнов В.В.");

        // Полиморфный обзор (использует геттеры в toString)
        Uchashchiyc[] people = { pupil, student, aspirant };
        for (Uchashchiyc person : people) {
            System.out.println(person + " → " + person.uchebnoeZavedenie());
        }

        // Явное использование всех геттеров: базовые + специфичные
        System.out.println("\nДетали школьника:");
        System.out.println("ФИО: " + pupil.getFullName());
        System.out.println("Пол: " + pupil.getGender());
        System.out.println("Возраст: " + pupil.getAge());
        System.out.println("Класс: " + pupil.getClassNumber() + pupil.getClassLetter());

        System.out.println("\nДетали студента:");
        System.out.println("ФИО: " + student.getFullName());
        System.out.println("Пол: " + student.getGender());
        System.out.println("Возраст: " + student.getAge());
        System.out.println("Факультет: " + student.getFaculty());
        System.out.println("Специальность: " + student.getSpecialty());
        System.out.println("Группа: " + student.getGroupNumber());
        student.setGroupNumber("ФМ-202");
        System.out.println("Новая группа: " + student.getGroupNumber());

        System.out.println("\nДетали аспиранта:");
        System.out.println("ФИО: " + aspirant.getFullName());
        System.out.println("Пол: " + aspirant.getGender());
        System.out.println("Возраст: " + aspirant.getAge());
        System.out.println("Тема: " + aspirant.getResearchTopic());
        System.out.println("Руководитель: " + aspirant.getSupervisor());
    }
}
