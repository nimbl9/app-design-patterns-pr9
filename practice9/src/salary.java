import java.util.ArrayList;
import java.util.List;

abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public abstract void display(int level);
    public abstract double getBudget();
    public abstract int getEmployeeCount();

    public void add(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }

    public void remove(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }

    public OrganizationComponent findByName(String name) {
        return null;
    }
}

class Employee extends OrganizationComponent {
    private String position;
    private double salary;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    public String getPosition() {
        return position;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public void display(int level) {
        System.out.println(repeat("-", level) + " " + name + " (" + position + "), зарплата: " + salary + " тг");
    }

    @Override
    public double getBudget() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public OrganizationComponent findByName(String n) {
        if (this.name.equalsIgnoreCase(n)) return this;
        return null;
    }

    private String repeat(String s, int n) {
        return new String(new char[n]).replace("\0", s);
    }
}

class Department extends OrganizationComponent {
    private List<OrganizationComponent> components = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    @Override
    public void add(OrganizationComponent component) {
        components.add(component);
    }

    @Override
    public void remove(OrganizationComponent component) {
        components.remove(component);
    }

    @Override
    public void display(int level) {
        System.out.println(repeat("=", level) + " Отдел: " + name);
        for (OrganizationComponent c : components) {
            c.display(level + 2);
        }
    }

    @Override
    public double getBudget() {
        double total = 0;
        for (OrganizationComponent c : components) {
            total += c.getBudget();
        }
        return total;
    }

    @Override
    public int getEmployeeCount() {
        int total = 0;
        for (OrganizationComponent c : components) {
            total += c.getEmployeeCount();
        }
        return total;
    }

    @Override
    public OrganizationComponent findByName(String n) {
        if (this.name.equalsIgnoreCase(n)) return this;
        for (OrganizationComponent c : components) {
            OrganizationComponent found = c.findByName(n);
            if (found != null) return found;
        }
        return null;
    }

    private String repeat(String s, int n) {
        return new String(new char[n]).replace("\0", s);
    }
}

public class salary {
    public static void main(String[] args) {
        Department head = new Department("Главный офис");
        Department finance = new Department("Финансовый отдел");
        Department it = new Department("IT отдел");
        Department branch = new Department("Филиал в Шымкенте");

        Employee aidar = new Employee("Айдар", "директор", 450000);
        Employee diana = new Employee("Диана", "бухгалтер", 280000);
        Employee timur = new Employee("Тимур", "системный администратор", 320000);
        Employee madina = new Employee("Мадина", "руководитель филиала", 300000);
        Employee asel = new Employee("Асель", "консультант", 180000);

        head.add(aidar);
        head.add(finance);
        head.add(it);
        head.add(branch);

        finance.add(diana);
        it.add(timur);
        branch.add(madina);
        branch.add(asel);

        System.out.println("=======================");
        head.display(1);
        System.out.println("=======================");
        System.out.println("Общий бюджет организации: " + head.getBudget() + " тг");
        System.out.println("Общее количество сотрудников: " + head.getEmployeeCount());

        System.out.println("=======================");
        System.out.println("Поиск сотрудника: Мадина");
        OrganizationComponent found = head.findByName("Мадина");
        if (found != null) {
            found.display(1);
        } else {
            System.out.println("Сотрудник не найден.");
        }
    }
}