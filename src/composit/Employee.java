package composit;
import java.util.ArrayList;
import java.util.List;

public class Employee {
    private String name;
    private String dept;
    private int salary;
    private List<Employee> subordinates;

    public Employee(String name, String dept, int salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.subordinates = new ArrayList<>();
    }

    // إضافة موظف فرعي
    public void setSubordinates(Employee e) {
        subordinates.add(e);
    }

    // إزالة موظف فرعي
    public void remove(Employee e) {
        subordinates.remove(e);
    }

    // الحصول على الموظفين الفرعيين
    public List<Employee> getSubordinates() {
        return subordinates;
    }

    @Override
    public String toString() {
        return "Employee: [Name: " + name + ", Dept: " + dept + ", Salary: " + salary + "]";
    }
}
