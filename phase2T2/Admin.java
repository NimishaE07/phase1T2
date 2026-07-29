class Person {
    String name;
    int age;
}

class Student extends Person {
    void displayStudent() {
        System.out.println("Student: " + name + " Age: " + age);
    }
}

class Faculty extends Person {
    void displayFaculty() {
        System.out.println("Faculty: " + name + " Age: " + age);
    }
}

class Admin extends Person {
    void displayAdmin() {
        System.out.println("Admin: " + name + " Age: " + age);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Nimisha";
        s.age = 20;
        s.displayStudent();

        Faculty f = new Faculty();
        f.name = "Ravi";
        f.age = 40;
        f.displayFaculty();

        Admin a = new Admin();
        a.name = "Kiran";
        a.age = 35;
        a.displayAdmin();
    }
}