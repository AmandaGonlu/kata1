package software.ulpgc;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Ana", 2004);
        System.out.println("Estudiante: " + student.getName());
        System.out.println("Edad aproximada: " + student.calculateAge());
    }
}
