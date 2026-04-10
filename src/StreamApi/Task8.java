package StreamApi;

import java.time.Period;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//Sort a list of Employee objects by age, and within each age group, by name.
public class Task8 {
    static void main() {
        record Employee(String name, int age){}

        List<Employee> employeeList = Arrays.asList(
                new Employee("John", 25),
                new Employee("Alice", 30),
                new Employee("Bob", 25),
                new Employee("Charlie", 30));

        List<Employee> collect = employeeList.stream()
                .sorted(
                        Comparator.comparingInt(Employee::age)
                                .thenComparing(Employee::name)
                )
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
