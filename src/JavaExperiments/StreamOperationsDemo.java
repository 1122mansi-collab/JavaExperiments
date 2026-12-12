package JavaExperiments;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamOperationsDemo {

    static class Employee {
        private final int id;
        private final String name;
        private final String department;
        private final double salary;

        Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getDepartment() {
            return department;
        }

        public double getSalary() {
            return salary;
        }

        @Override
        public String toString() {
            return String.format("%s (%s, ₹%.0f)", name, department, salary);
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Aarav", "Engineering", 75000));
        employees.add(new Employee(2, "Mansi", "AI-ML", 92000));
        employees.add(new Employee(3, "Rohan", "Engineering", 65000));
        employees.add(new Employee(4, "Priya", "HR", 55000));
        employees.add(new Employee(5, "Kabir", "AI-ML", 80000));
        employees.add(new Employee(6, "Ananya", "Engineering", 92000));
        employees.add(new Employee(7, "Vikram", "Sales", 60000));

        // 1. Comparison: Conventional loop vs. Stream API (Engineering names with salary >= 70,000)
        List<String> loopResult = new ArrayList<>();
        for (Employee emp : employees) {
            if ("Engineering".equals(emp.getDepartment()) && emp.getSalary() >= 70000) {
                loopResult.add(emp.getName().toUpperCase());
            }
        }

        List<String> streamResult = employees.stream()
                .filter(emp -> "Engineering".equals(emp.getDepartment()) && emp.getSalary() >= 70000)
                .map(emp -> emp.getName().toUpperCase())
                .toList();

        System.out.println("--- Loop vs. Stream Comparison ---");
        System.out.println("Conventional loop : " + loopResult);
        System.out.println("Stream pipeline   : " + streamResult);

        // 2. Intermediate operations: filter, map, distinct, sorted, skip, limit
        System.out.println("\n--- Distinct Salaries Sorted Descending (skip 1, limit 3) ---");
        List<Double> topSalariesAfterFirst = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .limit(3)
                .toList();
        System.out.println(topSalariesAfterFirst);

        // 3. Terminal operations: count, min, max, findFirst, anyMatch, reduce
        long highPaidCount = employees.stream()
                .filter(emp -> emp.getSalary() >= 75000)
                .count();

        Optional<Employee> lowestPaid = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary));

        Optional<Employee> highestPaid = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));

        Optional<Employee> firstAiMl = employees.stream()
                .filter(emp -> "AI-ML".equals(emp.getDepartment()))
                .findFirst();

        boolean hasInternPay = employees.stream()
                .anyMatch(emp -> emp.getSalary() < 40000);

        double totalPayroll = employees.stream()
                .map(Employee::getSalary)
                .reduce(0.0, Double::sum);

        System.out.println("\n--- Terminal Operations ---");
        System.out.println("Employees earning >= ₹75,000 : " + highPaidCount);
        lowestPaid.ifPresent(emp -> System.out.println("Lowest paid employee         : " + emp));
        highestPaid.ifPresent(emp -> System.out.println("Highest paid employee        : " + emp));
        firstAiMl.ifPresent(emp -> System.out.println("First AI-ML employee         : " + emp));
        System.out.println("Any salary below ₹40,000     : " + hasInternPay);
        System.out.printf("Total payroll (via reduce)   : ₹%.2f%n", totalPayroll);
    }
}