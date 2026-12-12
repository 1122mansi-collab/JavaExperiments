package JavaExperiments;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class GenericsAndFileHandlingDemo {

    // 1. Generic class with store() and get()
    static class Repository<T> {
        private T item;

        public void store(T item) {
            this.item = item;
        }

        public T get() {
            return item;
        }
    }

    static class Student {
        private int id;
        private String name;
        private String course;
        private double marks;

        Student(int id, String name, String course, double marks) {
            this.id = id;
            this.name = name;
            this.course = course;
            this.marks = marks;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getCourse() {
            return course;
        }

        public double getMarks() {
            return marks;
        }

        public void setMarks(double marks) {
            this.marks = marks;
        }

        public String toCsvLine() {
            return id + "," + name + "," + course + "," + marks;
        }

        @Override
        public String toString() {
            return String.format("ID: %d | Name: %s | Course: %s | Marks: %.1f", id, name, course, marks);
        }
    }

    public static void main(String[] args) {
        // --- Part A: Generics Demo ---
        Repository<String> stringRepo = new Repository<>();
        stringRepo.store("Lab 58-60 Generics");

        Repository<Integer> intRepo = new Repository<>();
        intRepo.store(2026);

        Repository<Student> studentRepo = new Repository<>();
        studentRepo.store(new Student(101, "Mansi", "CSE-AIML", 92.5));

        System.out.println("=== Generic Repository Demo ===");
        System.out.println("String  : " + stringRepo.get());
        System.out.println("Integer : " + intRepo.get());
        System.out.println("Student : " + studentRepo.get());

        // --- Part B: File Handling + ArrayList + Search + Update ---
        Path inputPath = Paths.get("students_input.csv");
        Path outputPath = Paths.get("students_updated.csv");

        try {
            createSampleCsvIfMissing(inputPath);

            List<Student> students = readStudentsFromCsv(inputPath);
            System.out.println("\n=== Loaded Students (" + students.size() + ") ===");
            students.forEach(System.out::println);

            // Search operation
            int searchId = 102;
            Student found = findStudentById(students, searchId);
            System.out.println("\n=== Search Result for ID " + searchId + " ===");
            System.out.println(found != null ? found : "Student not found.");

            // Update operation (increase marks for ID 102)
            boolean updated = updateStudentMarks(students, 102, 95.0);
            System.out.println("\n=== Update Operation ===");
            System.out.println(updated ? "Updated marks for ID 102 to 95.0." : "ID 102 not found for update.");

            // Write updated records to output file
            writeStudentsToCsv(outputPath, students);
            System.out.println("\nUpdated records written to: " + outputPath.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("File I/O error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createSampleCsvIfMissing(Path path) throws IOException {
        if (Files.exists(path)) {
            return;
        }
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write("id,name,course,marks");
            writer.newLine();
            writer.write("101,Mansi,CSE-AIML,92.5");
            writer.newLine();
            writer.write("102,Rohan,CSE,84.0");
            writer.newLine();
            writer.write("103,Priya,IT,88.5");
            writer.newLine();
        }
    }

    private static List<Student> readStudentsFromCsv(Path path) throws IOException {
        List<Student> list = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                if (lineNumber == 1 && trimmed.toLowerCase().startsWith("id,")) {
                    continue; // skip header row
                }

                String[] parts = trimmed.split(",");
                if (parts.length != 4) {
                    System.err.println("Skipping malformed line " + lineNumber + ": " + trimmed);
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String course = parts[2].trim();
                    double marks = Double.parseDouble(parts[3].trim());

                    if (name.isEmpty() || course.isEmpty() || marks < 0 || marks > 100) {
                        System.err.println("Skipping invalid data at line " + lineNumber + ": " + trimmed);
                        continue;
                    }

                    list.add(new Student(id, name, course, marks));
                } catch (NumberFormatException ex) {
                    System.err.println("Skipping non-numeric field at line " + lineNumber + ": " + trimmed);
                }
            }
        }
        return list;
    }

    private static Student findStudentById(List<Student> students, int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    private static boolean updateStudentMarks(List<Student> students, int id, double newMarks) {
        Student target = findStudentById(students, id);
        if (target == null) {
            return false;
        }
        target.setMarks(newMarks);
        return true;
    }

    private static void writeStudentsToCsv(Path path, List<Student> students) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write("id,name,course,marks");
            writer.newLine();
            for (Student s : students) {
                writer.write(s.toCsvLine());
                writer.newLine();
            }
        }
    }
}