class University {
    String universityName;
    String location;

    University(String universityName, String location) {
        this.universityName = universityName;
        this.location = location;
    }

    // Inner class
    class Department {
        String deptName;
        String hodName;

        Department(String deptName, String hodName) {
            this.deptName = deptName;
            this.hodName = hodName;
        }

        void displayDetails() {
            // Inner class can access outer class fields directly
            System.out.println("University Name: " + universityName);
            System.out.println("Location: " + location);
            System.out.println("Department Name: " + deptName);
            System.out.println("Head of Department: " + hodName);
        }
    }
}

public class Univ_Dept {
    public static void main(String[] args) {
        // Create outer class object
        University uni = new University("KIIT University", "Bhubaneswar");

        // Create inner class object using outer class object
        University.Department dept = uni.new Department("Computer Science", "Dr. Sidharth Ambani");

        // Display details
        dept.displayDetails();
    }
}
