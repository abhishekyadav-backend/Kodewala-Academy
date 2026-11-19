package practice;
class Employee {

    Employee() {
        System.out.println("Employee Constructor");
    }
}

 class Manager extends Employee {

    Manager() {
        super();
        System.out.println("Manager Constructor");
    }

    public static void main(String[] args) {

        Manager m = new Manager();
    }
}

