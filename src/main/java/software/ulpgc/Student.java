package software.ulpgc;

import java.time.LocalDate;

public class Student {
    private final String name;
    private final int birthYear;

    public Student(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    public String getName() {
        return name;
    }

    public int calculateAge() {
        return LocalDate.now().getYear() - birthYear;
    }
}
