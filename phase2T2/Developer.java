class Employee {
    int employeeId;
    String employeeName;
    double salary;

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    public static void main(String[] args) {
        Developer d = new Developer();

        d.employeeId = 101;
        d.employeeName = "Rahul";
        d.salary = 60000;
        d.programmingLanguage = "Java";

        d.displayEmployee();
        System.out.println("Language: " + d.programmingLanguage);
    }
}