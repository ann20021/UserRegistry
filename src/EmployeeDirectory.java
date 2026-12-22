import java.util.*;
import java.util.stream.Collectors;

public class EmployeeDirectory {

    public static record Employee (String name, String department, int salary) {
    }

    public static Optional<String> findHighestPaidInDepartment(List<Employee> employees, String department) {

        if ((employees == null)||(department == null)){
            return Optional.empty();
        }

        return employees.stream()
                .filter(Objects::nonNull)
                .filter(e -> department.equalsIgnoreCase(e.department()))
                .max(Comparator.comparing(Employee::salary))
                .map(n -> n.name());



    }

    public static void main (String[] args){
        List<Employee> employees = Arrays.asList(
                new Employee("Анна", "QA", 140000),
                new Employee("Борис", "DEV", 210000),
                null,
                new Employee("Виктор", "qa", 185000),
                new Employee("Галина", null, 160000),
                new Employee("Дмитрий", "QA", 170000)
        );

        System.out.println(findHighestPaidInDepartment(employees, "Qa"));

    }
}
