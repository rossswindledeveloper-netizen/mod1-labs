package lab8;

public class Program2 {

    public static void main(String[] args) {

        Manager manager = new Manager(
                "Ross",
                "Development Manager"
        );

        Employee employee1 = new Employee(
                "John",
                "Software Developer"
        );

        Employee employee2 = new Employee(
                "Sarah",
                "Business Analyst"
        );

        Employee employee3 = new Employee(
                "James",
                "Tester"
        );

        SkilledWorker skilledWorker = new SkilledWorker(
                "Emma",
                "Senior Developer"
        );

        skilledWorker.addSkill("Java");
        skilledWorker.addSkill("SQL");
        skilledWorker.addSkill("HTML");

        manager.addEmployee(employee1);
        manager.addEmployee(employee2);
        manager.addEmployee(employee3);
        manager.addEmployee(skilledWorker);

        System.out.println(manager.getInfo());
    }
}