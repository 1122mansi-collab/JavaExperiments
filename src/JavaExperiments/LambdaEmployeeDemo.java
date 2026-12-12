package JavaExperiments;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaEmployeeDemo {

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

        public static int compareBySalaryDesc(Employee e1, Employee e2) {
            return Double.compare(e2.salary, e1.salary);
        }

        public void printSummary() {
            System.out.printf("ID: %-4d | Name: %-12s | Dept: %-10s | Salary: ₹%.2f%n",
                    id, name, department, salary);
        }

        @Override
        public String toString() {
            return String.format("%s (%s, ₹%.0f)", name, department, salary);
        }
    }

    static class ReportPrinter {
        public void logHeader(String title) {
            System.out.println("\n=== " + title + " ===");
        }
    }

    public static void main(String[] args) {
        ReportPrinter printer = new ReportPrinter();
        Consumer<String> sectionTitle = printer::logHeader; // Bound instance method reference

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Aarav", "Engineering", 75000));
        employees.add(new Employee(102, "Mansi", "AI-ML", 92000));
        employees.add(new Employee(103, "Rohan", "Engineering", 64000));
        employees.add(new Employee(104, "Priya", "HR", 58000));
        employees.add(new Employee(105, "Kabir", "AI-ML", 81000));

        // 1. Sort using an anonymous Comparator class (by name)
        List<Employee> sortedByName = new ArrayList<>(employees);
        sortedByName.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.getName().compareToIgnoreCase(e2.getName());
            }
        });
        sectionTitle.accept("Sorted by Name (Anonymous Comparator)");
        sortedByName.forEach(Employee::printSummary); // Unbound instance method reference

        // 2. Sort using a lambda expression (by salary ascending)
        List<Employee> sortedBySalaryAsc = new ArrayList<>(employees);
        sortedBySalaryAsc.sort((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));
        sectionTitle.accept("Sorted by Salary Ascending (Lambda)");
        sortedBySalaryAsc.forEach(System.out::println);

        // 3. Sort using a static method reference (by salary descending)
        List<Employee> sortedBySalaryDesc = new ArrayList<>(employees);
        sortedBySalaryDesc.sort(Employee::compareBySalaryDesc);
        sectionTitle.accept("Sorted by Salary Descending (Static Method Reference)");
        sortedBySalaryDesc.forEach(Employee::printSummary);

        // 4. Predicate: filter employees earning >= ₹75,000
        Predicate<Employee> highEarner = emp -> emp.getSalary() >= 75000;

        // 5. Function: transform an Employee into a formatted label string
        Function<Employee, String> toBadgeLabel = emp -> emp.getName() + " [" + emp.getDepartment() + "]";

        // 6. Consumer: display filtered records
        Consumer<Employee> displayEmployee = emp -> System.out.println("  -> " + toBadgeLabel.apply(emp) + " (₹" + emp.getSalary() + ")");

        sectionTitle.accept("High Earners (>= ₹75,000) using Predicate, Function & Consumer");
        for (Employee emp : employees) {
            if (highEarner.test(emp)) {
                displayEmployee.accept(emp);
            }
        }

        // 7. Supplier: generate a default/new Employee object
        Supplier<Employee> defaultInternSupplier = () -> new Employee(999, "NewJoinee", "Engineering", 45000);
        sectionTitle.accept("Generated via Supplier");
        System.out.println(defaultInternSupplier.get());
    }
}
