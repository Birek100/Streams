import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    private final String name;
    private final String department;
    private final double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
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
        return name + " (" + department + ") - " + salary + " zł";
    }
}

public class zad3 {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Anna Kowalska", "IT", 8000.00),
            new Employee("Jan Nowak", "IT", 7500.00),
            new Employee("Maria Wiśniewska", "HR", 4500.00),
            new Employee("Piotr Zieliński", "IT", 9000.00),
            new Employee("Katarzyna Lewandowska", "HR", 4800.00),
            new Employee("Tomasz Kamiński", "Sprzedaż", 5500.00),
            new Employee("Agnieszka Wójcik", "Sprzedaż", 6000.00),
            new Employee("Michał Kowalczyk", "IT", 8500.00),
            new Employee("Ewa Szymańska", "HR", 5000.00),
            new Employee("Paweł Dąbrowski", "Sprzedaż", 5800.00),
            new Employee("Magdalena Król", "Marketing", 6500.00),
            new Employee("Krzysztof Piotrowski", "Marketing", 7000.00),
            new Employee("Joanna Grabowska", "HR", 4200.00),
            new Employee("Adam Pawlak", "Sprzedaż", 6200.00)
        );

      

       Map<String, Double> result = employees.stream()
                                            .collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.averagingDouble(e -> e.getSalary())))
                                            .entrySet()
                                            .stream()
                                            .filter(r -> r.getValue() > 5000)
                                            .collect(Collectors.toMap( Map.Entry::getKey, 
                                                entry -> Math.round(entry.getValue() * 100.0) / 100.0 ));

        System.out.println(result);
    }
}

/*
**Oczekiwany wynik:**
```java
{
"IT" = 8250.00,
"Sprzedaż" = 5875.00,
"Marketing" = 6750.00
}
```
(Dział HR ma średnią 4625.00, więc nie powinien być uwzględniony)

**Wymagania:**
- Użyj Stream API
- Użyj `Collectors.groupingBy()`
- Użyj `Collectors.averagingDouble()`
- Zaokrąglij wyniki do 2 miejsc po przecinku
- Filtruj działy ze średnią pensją > 5000
- Zwróć `Map<String, Double>`
*/