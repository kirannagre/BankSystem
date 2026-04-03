package Javaclass;


class User {
    // Base method to be overridden
    public void showDashboard() {
        System.out.println("Generic User Dashboard");
    }
}

// Admin class overrides showDashboard
class Admin extends User {
    @Override
    public void showDashboard() {
        System.out.println("Admin Dashboard: Manage users, view reports, system settings");
    }
}

// Manager class overrides showDashboard
class Manager extends User {
    @Override
    public void showDashboard() {
        System.out.println("Manager Dashboard: View team performance, assign tasks");
    }
}

// Customer class overrides showDashboard
class Customer extends User {
    @Override
    public void showDashboard() {
        System.out.println("Customer Dashboard: View products, track orders, make payments");
    }
}

// Main class to test method overriding
public class DashboardDemo {
    public static void main(String[] args) {
        // Create different user role objects
        User user1 = new Admin();
        User user2 = new Manager();
        User user3 = new Customer();

        // Method overriding in action
        user1.showDashboard();  // Calls Admin's version
        user2.showDashboard();  // Calls Manager's version
        user3.showDashboard();  // Calls Customer's version
    }
}
