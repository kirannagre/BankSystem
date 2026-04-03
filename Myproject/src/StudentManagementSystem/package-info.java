package StudentManagementSystem;

//Base Class
class Employee {
 String name;
 double salary;

 // Constructor
 Employee(String name, double salary) {
     this.name = name;
     this.salary = salary;
 }

 // Method to display employee details
 void displayDetails() {
     System.out.println("Name: " + name);
     System.out.println("Salary: $" + salary);
 }
}

//Subclass - Manager
class Manager extends Employee {
 String department;

 Manager(String name, double salary, String department) {
     super(name, salary); // Call base class constructor
     this.department = department;
 }

 @Override
 void displayDetails() {
     super.displayDetails(); // Call base class method
     System.out.println("Department: " + department);
 }
}

//Subclass - Developer
class Developer extends Employee {
 String programmingLanguage;

 Developer(String name, double salary, String programmingLanguage) {
     super(name, salary);
     this.programmingLanguage = programmingLanguage;
 }

 @Override
 void displayDetails() {
     super.displayDetails();
     System.out.println("Programming Language: " + programmingLanguage);
 }
}

//Main Class
class InheritanceExample {
 public static void main(String[] args) {
     Manager m1 = new Manager("Alice", 85000, "HR");
     Developer d1 = new Developer("Bob", 95000, "Java");

     System.out.println("Manager Details:");
     m1.displayDetails();

     System.out.println("\nDeveloper Details:");
     d1.displayDetails();
 }
}
