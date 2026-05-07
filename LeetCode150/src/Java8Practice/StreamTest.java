package Java8Practice;
import java.util.*;
import java.util.stream.*;
public class StreamTest {
	public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1L, "John", "IT", 90000.0),
                new Employee(2L, "Alice", "HR", 120000.0),
                new Employee(3L, "Bob", "IT", 150000.0),
                new Employee(4L, "David", "Finance", 150000.0), // duplicate highest
                new Employee(5L, "Eva", "IT", 110000.0),
                new Employee(6L, "Sam", "HR", 95000.0)
        );

        
        // Getting IT's 2nd highest Salary
        
        Double secondHighest = employees.stream().filter(e->"IT".equalsIgnoreCase(e.getDepartment()))
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        
        List<String> epmNameList = employees.stream().map(e->e.getName()).distinct().collect(Collectors.toList());

        System.out.println("Second Highest Salary: " + secondHighest);
        System.out.println(epmNameList);
        
        
        List<Integer> l1 = Arrays.asList(1,2,3,4,5,6,7,8,9);
        
        List<Integer> even = l1.stream().filter(i->i%2==0).collect(Collectors.toList());
        
        System.out.println(even);
    }
}
