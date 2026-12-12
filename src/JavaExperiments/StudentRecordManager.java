package JavaExperiments;


import java.util.*;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo +
                ", Name: " + name +
                ", Marks: " + marks);
    }
}

public class StudentRecordManager {

    static ArrayList<Student> students = new ArrayList<>();
    static HashSet<Integer> uniqueIds = new HashSet<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();

    static void addStudent(int id, String name, double marks) {

        if (uniqueIds.contains(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        Student s = new Student(id, name, marks);

        students.add(s);
        uniqueIds.add(id);
        studentMap.put(id, s);

        System.out.println("Student added successfully!");
    }

    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent(int id) {

        Student s = studentMap.get(id);

        if (s != null) {
            System.out.println("Student Found:");
            s.display();
        } else {
            System.out.println("Student not found!");
        }
    }

    static void updateStudent(int id, String name, double marks) {

        Student s = studentMap.get(id);

        if (s != null) {
            s.name = name;
            s.marks = marks;
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    static void deleteStudent(int id) {

        Student s = studentMap.remove(id);

        if (s != null) {
            students.remove(s);
            uniqueIds.remove(id);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    static void sortStudents() {

        students.sort(Comparator.comparingDouble(s -> s.marks));

        System.out.println("Students sorted by marks:");

        displayStudents();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- STUDENT RECORD MANAGER ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort by Marks");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    addStudent(id, name, marks);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    searchStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Roll Number: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    updateStudent(updateId, newName, newMarks);
                    break;

                case 5:
                    System.out.print("Enter Roll Number: ");
                    deleteStudent(sc.nextInt());
                    break;

                case 6:
                    sortStudents();
                    break;

                case 7:
                    System.out.println("Program Terminated.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
