import java.util.*;

abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public abstract void displayInfo();

}

class Student extends Person {
    private int studentId;
    private String major;

    public Student(String name, int age, int studentId, String major) {
        super(name, age);
        this.studentId = studentId;
        this.major = major;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName() + ", Age: " + getAge() + ", Student ID: " + getStudentId() + ", Major: "
                + getMajor() +"\n");
    }
}

interface CrudOperations {
    void create(Student student);

    void read(int studentId);

    void update(int studentId, Student student);

    void delete(int studentId);
}

class StudentManagementSystem implements CrudOperations {
    ArrayList<Student> students = new ArrayList<>();

    @Override
    public void create(Student student) {
        students.add(student);
    }

    @Override
    public void read(int studentId) {
        int i = 0;
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                student.displayInfo();
                i = 1;
                break;
            }
        }
        if (i != 1) {
            System.out.println("Student not found : " + studentId +"\n");
        }

    }

    @Override
    public void update(int studentId, Student student) {
        int find = 0;
        for (int i = 0; i < students.size(); i++) {
            Student tampNow = students.get(i);

            if (tampNow.getStudentId() == studentId) {
                students.set(i, student);
                find = 1;
                System.out.println("Student with ID " + studentId + " has been updated.\n");
                break;
            }
        }
        if (find != 1) {
            System.out.println("Student not found : " + studentId +"\n");
        }
    }

    @Override
    public void delete(int studentId) {
        int find = 0;
        for (int i = 0; i < students.size(); i++) {
            Student tampNow = students.get(i);

            if (tampNow.getStudentId() == studentId) {
                students.remove(i);
                find = 1;
                System.out.println("Student with ID " + studentId + " has been deleted.\n");
                break;
            }
        }
        if (find != 1) {
            System.out.println("Student not found : " + studentId +"\n");
        }
    }

}

public class Main {
    public static void main(String[] args) throws Exception {
        StudentManagementSystem managementSystem = new StudentManagementSystem();
        Scanner inp = new Scanner(System.in);

        while (true) {
            System.out.println("Student Management System");
            System.out.println("1. Create Student");
            System.out.println("2. Read Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice : ");
            int choice = inp.nextInt();
            inp.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name : ");
                    String name = inp.nextLine();
                    System.out.print("Enter age : ");
                    int age = inp.nextInt();
                    inp.nextLine();
                    System.out.print("Enter student ID : ");
                    int id = inp.nextInt();
                    inp.nextLine();
                    System.out.print("Enter major : ");
                    String major = inp.nextLine();

                    Student student = new Student(name, age, id, major);
                    managementSystem.create(student);
                    System.out.println("Student created : " + id +"\n");
                    break;
                case 2:
                    System.out.print("Enter student ID to read: ");
                    id = inp.nextInt();
                    managementSystem.read(id);
                    break;
                case 3:
                    System.out.print("Enter student ID to Update: ");
                    id = inp.nextInt();
                    inp.nextLine();
                    System.out.print("Enter new name : ");
                    name = inp.nextLine();
                    System.out.print("Enter new age : ");
                    age = inp.nextInt();
                    inp.nextLine();
                    System.out.print("Enter new major : ");
                    major = inp.nextLine();

                    student = new Student(name, age, id, major);
                    managementSystem.update(id, student);
                    break;
                case 4:
                    System.out.print("Enter student ID to delete: ");
                    id = inp.nextInt();
                    managementSystem.delete(id);
                    break;
                case 5:
                    System.out.println("Program ditutup\n");
                    inp.close();
                    return;
                default:
                    System.out.println("Invalid!");
                    break;
            }
        }

    }
}
