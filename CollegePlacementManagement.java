package Placement;

import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    String department;
    double cgpa;

    Student(int rollNo, String name, String department, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    void displayStudent() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("CGPA: " + cgpa);
        System.out.println("-------------------------");
    }
}

class Company {

    int companyId;
    String companyName;
    String jobRole;
    double packageAmount;
    double minimumCGPA;

    Company(int companyId, String companyName, String jobRole,
            double packageAmount, double minimumCGPA) {

        this.companyId = companyId;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.packageAmount = packageAmount;
        this.minimumCGPA = minimumCGPA;
    }

    void displayCompany() {
        System.out.println("Company ID: " + companyId);
        System.out.println("Company Name: " + companyName);
        System.out.println("Job Role: " + jobRole);
        System.out.println("Package: " + packageAmount + " LPA");
        System.out.println("Minimum CGPA: " + minimumCGPA);
        System.out.println("-------------------------");
    }
}

public class CollegePlacementManagement {

    static Scanner sc = new Scanner(System.in);

    static Student students[] = new Student[100];
    static Company companies[] = new Company[100];

    static String applications[] = new String[100];

    static int studentCount = 0;
    static int companyCount = 0;
    static int applicationCount = 0;

    static void registerStudent() {

        System.out.println("\n--- Student Registration ---");

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        students[studentCount] =
            new Student(roll, name, department, cgpa);

        studentCount++;

        System.out.println("Student Registered Successfully!");
    }

    static void viewStudents() {

        System.out.println("\n--- Student Details ---");

        for (int i = 0; i < studentCount; i++) {
            students[i].displayStudent();
        }

        if (studentCount == 0) {
            System.out.println("No students registered.");
        }
    }

    static void addCompany() {

        System.out.println("\n--- Add Company ---");

        System.out.print("Enter Company ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Company Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Job Role: ");
        String role = sc.nextLine();

        System.out.print("Enter Package (LPA): ");
        double salary = sc.nextDouble();

        System.out.print("Enter Minimum CGPA: ");
        double minCgpa = sc.nextDouble();

        companies[companyCount] =
            new Company(id, name, role, salary, minCgpa);

        companyCount++;

        System.out.println("Company Added Successfully!");
    }

    static void viewCompanies() {

        System.out.println("\n--- Company Details ---");

        for (int i = 0; i < companyCount; i++) {
            companies[i].displayCompany();
        }

        if (companyCount == 0) {
            System.out.println("No companies available.");
        }
    }

    static void applyForPlacement() {

        System.out.println("\n--- Apply for Placement ---");

        System.out.print("Enter Student Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter Company ID: ");
        int id = sc.nextInt();

        Student selectedStudent = null;
        Company selectedCompany = null;

        for (int i = 0; i < studentCount; i++) {

            if (students[i].rollNo == roll) {
                selectedStudent = students[i];
            }
        }

        for (int i = 0; i < companyCount; i++) {

            if (companies[i].companyId == id) {
                selectedCompany = companies[i];
            }
        }

        if (selectedStudent != null && selectedCompany != null) {

            if (selectedStudent.cgpa >= selectedCompany.minimumCGPA) {

                applications[applicationCount] =
                    selectedStudent.name + " applied for "
                    + selectedCompany.companyName;

                applicationCount++;

                System.out.println("Application Submitted Successfully!");

            } else {

                System.out.println("Student is not eligible for this company.");
            }

        } else {

            System.out.println("Student or Company not found.");
        }
    }

    static void viewApplications() {

        System.out.println("\n--- Placement Applications ---");

        for (int i = 0; i < applicationCount; i++) {
            System.out.println((i + 1) + ". " + applications[i]);
        }

        if (applicationCount == 0) {
            System.out.println("No applications submitted.");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println(" COLLEGE PLACEMENT MANAGEMENT ");
            System.out.println("================================");

            System.out.println("1. Register Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Company");
            System.out.println("4. View Companies");
            System.out.println("5. Apply for Placement");
            System.out.println("6. View Applications");
            System.out.println("7. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    addCompany();
                    break;

                case 4:
                    viewCompanies();
                    break;

                case 5:
                    applyForPlacement();
                    break;

                case 6:
                    viewApplications();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
