package JavaExperiments;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamCollectorsReportDemo {

    static class Student {
        private final int id;
        private final String name;
        private final String course;
        private final double marks;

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

        @Override
        public String toString() {
            return String.format("%s (%s, %.1f)", name, course, marks);
        }
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(1, "Aarav", "CSE-AIML", 88.0),
                new Student(2, "Mansi", "CSE-AIML", 94.0),
                new Student(3, "Rohan", "CSE", 72.0),
                new Student(4, "Priya", "IT", 45.0),
                new Student(5, "Kabir", "CSE-AIML", 68.0),
                new Student(6, "Ananya", "CSE", 36.0),
                new Student(7, "Vikram", "IT", 81.5)
        );

        // 1. toList() and toSet()
        List<String> allNamesList = students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());

        Set<String> uniqueCourses = students.stream()
                .map(Student::getCourse)
                .collect(Collectors.toSet());

        System.out.println("--- toList() & toSet() ---");
        System.out.println("Names (List)   : " + allNamesList);
        System.out.println("Courses (Set)  : " + uniqueCourses);

        // 2. joining()
        String joinedNames = students.stream()
                .map(Student::getName)
                .collect(Collectors.joining(", ", "[Students: ", "]"));
        System.out.println("\n--- joining() ---");
        System.out.println(joinedNames);

        // 3. groupingBy() - group-wise records
        Map<String, List<Student>> studentsByCourse = students.stream()
                .collect(Collectors.groupingBy(Student::getCourse));

        System.out.println("\n--- groupingBy(course) ---");
        studentsByCourse.forEach((course, list) ->
                System.out.println(course + " -> " + list));

        // 4. partitioningBy() - pass (>= 50) vs fail (< 50)
        Map<Boolean, List<Student>> passFailPartition = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getMarks() >= 50.0));

        System.out.println("\n--- partitioningBy(marks >= 50) ---");
        System.out.println("Passed : " + passFailPartition.get(true));
        System.out.println("Failed : " + passFailPartition.get(false));

        // 5. counting() - count per course
        Map<String, Long> countPerCourse = students.stream()
                .collect(Collectors.groupingBy(Student::getCourse, Collectors.counting()));

        System.out.println("\n--- counting() per Course ---");
        countPerCourse.forEach((course, count) ->
                System.out.println(course + ": " + count + " student(s)"));

        // 6. summarizingDouble() - count, sum, min, average, max marks
        DoubleSummaryStatistics stats = students.stream()
                .collect(Collectors.summarizingDouble(Student::getMarks));

        System.out.println("\n--- summarizingDouble(marks) ---");
        System.out.println("Count   : " + stats.getCount());
        System.out.printf("Average : %.2f%n", stats.getAverage());
        System.out.printf("Minimum : %.1f%n", stats.getMin());
        System.out.printf("Maximum : %.1f%n", stats.getMax());
        System.out.printf("Sum     : %.1f%n", stats.getSum());
    }
}