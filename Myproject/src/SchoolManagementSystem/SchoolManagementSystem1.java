package SchoolManagementSystem;

import java.util.*;

// Parent class
class Person {
    int age;
    String name;
    String address;

    Person(int age, String name, String address) {
        this.age = age;
        this.name = name;
        this.address = address;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
    }
}

// Student class
class Student extends Person {
    private String studentId;
    private String course;

    Student(String name, int age, String address, String studentId, String course) {
        super(age, name, address);
        this.studentId = studentId;
        this.course = course;
    }

    @Override
    public void display() {
        System.out.println("\n--- Student Details ---");
        super.display();
        System.out.println("Student ID: " + studentId);
        System.out.println("Course: " + course);
    }
}

// Teacher class
class Teacher extends Person {
    private String teacherId;
    private double salary;
    private String subject;

    Teacher(String name, int age, String address, String teacherId, double salary, String subject) {
        super(age, name, address);
        this.teacherId = teacherId;
        this.salary = salary;
        this.subject = subject;
    }

    @Override
    public void display() {
        System.out.println("\n--- Teacher Details ---");
        super.display();
        System.out.println("Teacher ID: " + teacherId);
        System.out.println("Salary: " + salary);
        System.out.println("Subject: " + subject);
    }

}
// Main class
public class SchoolManagementSystem1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Person> people = new ArrayList<>();

        while (true) {
            System.out.println("\n===== School Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. View All Persons");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int sage = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Address: ");
                    String saddress = sc.nextLine();
                    System.out.print("Enter Student ID: ");
                    String sid = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String scourse = sc.nextLine();

                    people.add(new Student(sname, sage, saddress, sid, scourse));
                    System.out.println("✅ Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Teacher Name: ");
                    String tname = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int tage = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Address: ");
                    String taddress = sc.nextLine();
                    System.out.print("Enter Teacher ID: ");
                    String tid = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double tsalary = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Subject: ");
                    String tsubject = sc.nextLine();

                    people.add(new Teacher(tname, tage, taddress, tid, tsalary, tsubject));
                    System.out.println("✅ Teacher added successfully!");
                    break;

                case 3:
                    if (people.isEmpty()) {
                        System.out.println("No data found!");
                    } else {
                        for (Person p : people) {
                            p.display();
                        }
                    }
                    break;

                case 4:
                    System.out.println("👋 Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }
}


