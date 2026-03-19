package com.revworkforce.main;

import java.util.Scanner;

import com.revworkforce.enums.LeaveType;
import com.revworkforce.enums.Role;
import com.revworkforce.model.Employee;
import com.revworkforce.model.Goal;
import com.revworkforce.model.PerformanceReview;
import com.revworkforce.service.AuthService;
import com.revworkforce.service.EmployeeService;
import com.revworkforce.service.LeaveService;
import com.revworkforce.service.NotificationService;
import com.revworkforce.service.PerformanceService;

public class revworkforce {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthService authService = new AuthService();
        EmployeeService employeeService = new EmployeeService();
        LeaveService leaveService = new LeaveService();
        NotificationService notificationService = new NotificationService();
        PerformanceService performanceService = new PerformanceService();

        System.out.println("WELCOME TO REV WORKFORCE");
        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();

        System.out.print("Enter Password: ");
        String password = sc.next();

        Employee emp = authService.login(empId, password);

        if (emp == null) {
            System.out.println("Invalid Login");
            return;
        }

        System.out.println("Login Successful!");
        System.out.println("Welcome  " + emp.getName());

        if (emp.getRole() == Role.EMPLOYEE) {
            employeeMenu(sc, emp, leaveService,
                    employeeService, notificationService, performanceService);
        } else if (emp.getRole() == Role.MANAGER) {
            managerMenu(sc, emp, employeeService, leaveService, performanceService);
        } else if (emp.getRole() == Role.ADMIN) {
            adminMenu(sc, employeeService);
        }
    }

    // ================= EMPLOYEE MENU =================
    private static void employeeMenu(
            Scanner sc,
            Employee emp,
            LeaveService leaveService,
            EmployeeService employeeService,
            NotificationService notificationService,
            PerformanceService performanceService) {

        while (true) {

            System.out.println("\n===== EMPLOYEE MENU =====");
            System.out.println("1. Apply Leave");
            System.out.println("2. View My Leaves");
            System.out.println("3. View Leave Balance");
            System.out.println("4. View Holiday Calendar");
            System.out.println("5. View Reporting Manager");
            System.out.println("6. Edit Profile");
            System.out.println("7. Cancel Leave");
            System.out.println("8. View Notifications");
            System.out.println("9. Submit Performance Review");
            System.out.println("10. Add Goal");
            System.out.println("11. View My Goals");
            System.out.println("12. Update Goal Progress");
            System.out.println("13. View Manager Feedback");
            System.out.println("14. View Upcoming Birthdays");
            System.out.println("15. View Work Anniversaries");
            System.out.println("16. View Employee Directory");
            System.out.println("17. Logout");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("1.CASUAL  2.SICK  3.PAID");
                    int t = sc.nextInt();
                    LeaveType type =
                            (t == 1) ? LeaveType.CASUAL :
                                    (t == 2) ? LeaveType.SICK :
                                            LeaveType.PAID;
                    leaveService.applyLeave(emp.getEmpId(), type);
                    break;

                case 2:
                    leaveService.viewLeaves(emp.getEmpId());
                    break;

                case 3:
                    leaveService.viewLeaveBalance(emp.getEmpId());
                    break;

                case 4:
                    leaveService.viewHolidayCalendar();
                    break;

                case 5:
                    Employee manager = employeeService.getManager(emp.getManagerId());
                    if (manager != null) {
                        System.out.println("Name  : " + manager.getName());
                        System.out.println("Email : " + manager.getEmail());
                        System.out.println("Phone : " + manager.getPhone());
                    } else {
                        System.out.println("No manager assigned");
                    }
                    break;

                case 6:
                    System.out.print("Phone: ");
                    String phone = sc.next();
                    sc.nextLine();
                    System.out.print("Address: ");
                    String address = sc.nextLine();
                    System.out.print("Emergency Contact: ");
                    String emergency = sc.next();

                    boolean updated =
                            employeeService.updateProfile(
                                    emp.getEmpId(), phone, address, emergency);

                    System.out.println(updated ? "Profile updated" : "Update failed");
                    break;

                case 7:
                    System.out.print("Enter Leave ID: ");
                    int leaveId = sc.nextInt();
                    leaveService.cancelLeave(leaveId);
                    break;

                case 8:
                    notificationService.viewNotifications(emp.getEmpId());
                    break;

                case 9:
                    System.out.print("Review Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Achievements: ");
                    String ach = sc.nextLine();
                    System.out.print("Improvements: ");
                    String imp = sc.nextLine();
                    System.out.print("Self Rating (1-5): ");
                    int rating = sc.nextInt();

                    PerformanceReview review =
                            new PerformanceReview(
                                    emp.getEmpId(), year, ach, imp, rating);

                    performanceService.submitReview(review);
                    break;

                case 10:
                    sc.nextLine();
                    System.out.print("Goal Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Deadline (YYYY-MM-DD): ");
                    String deadline = sc.next();
                    System.out.print("Priority: ");
                    String priority = sc.next();

                    Goal goal =
                            new Goal(emp.getEmpId(), desc, deadline, priority);

                    performanceService.addGoal(goal);
                    break;

                case 11:
                    performanceService.viewGoals(emp.getEmpId());
                    break;

                case 12:
                    System.out.print("Goal ID: ");
                    int gid = sc.nextInt();
                    System.out.print("Progress %: ");
                    int prog = sc.nextInt();
                    performanceService.updateGoalProgress(gid, prog);
                    break;

                case 13:
                    performanceService.viewManagerFeedback(emp.getEmpId());
                    break;

                case 14:
                    employeeService.viewUpcomingBirthdays();
                    break;

                case 15:
                    employeeService.viewWorkAnniversaries();
                    break;

                case 16:
                    employeeService.viewEmployeeDirectory();
                    break;

                case 17:
                    System.out.println("Logged Out");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ================= MANAGER MENU =================
    private static void managerMenu(
            Scanner sc,
            Employee emp,
            EmployeeService employeeService,
            LeaveService leaveService,
            PerformanceService performanceService) {

        while (true) {

            System.out.println("\n===== MANAGER MENU =====");
            System.out.println("1. View My Team");
            System.out.println("2. View Team Leave Requests");
            System.out.println("3. View Team Leave Calendar");
            System.out.println("4. View Team Leave Balance");
            System.out.println("5. Approve / Reject Leave");
            System.out.println("6. Provide Performance Feedback");
            System.out.println("7. Logout");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    employeeService.viewReportees(emp.getEmpId());
                    break;

                case 2:
                    leaveService.viewTeamLeaves(emp.getEmpId());
                    break;

                case 3:
                    leaveService.viewTeamLeaveCalendar(emp.getEmpId());
                    break;

                case 4:
                    leaveService.viewTeamLeaveBalance(emp.getEmpId());
                    break;

                case 5:
                    System.out.print("Leave ID: ");
                    int lid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Approve (yes/no): ");
                    String ans = sc.nextLine();
                    System.out.print("Comment: ");
                    String comment = sc.nextLine();

                    leaveService.decideLeave(
                            lid,
                            ans.equalsIgnoreCase("yes"),
                            comment);
                    break;

                case 6:
                    System.out.print("Review ID: ");
                    int rid = sc.nextInt();
                    System.out.print("Employee ID: ");
                    int eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Feedback: ");
                    String fb = sc.nextLine();
                    System.out.print("Rating: ");
                    int r = sc.nextInt();

                    performanceService.provideFeedback(
                            rid, eid, fb, r);
                    break;

                case 7:
                    System.out.println("Logged Out");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ================= ADMIN MENU =================
    private static void adminMenu(
            Scanner sc,
            EmployeeService employeeService) {

        while (true) {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add New Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Logout");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Add Employee already implemented");
                    break;

                case 2:
                    employeeService.viewEmployeeDirectory();
                    break;

                case 3:
                    System.out.println("Update Employee already implemented");
                    break;

                case 4:
                    searchMenu(sc, employeeService);
                    break;

                case 5:
                    System.out.println("Logged Out");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ================= ADMIN SEARCH MENU =================
    private static void searchMenu(
            Scanner sc,
            EmployeeService employeeService) {

        System.out.println("\n--- Search Employee ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");
        System.out.println("4. Search by Designation");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option) {

            case 1:
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                employeeService.searchEmployeeById(id);
                break;

            case 2:
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                employeeService.searchEmployeeByName(name);
                break;

            case 3:
                System.out.print("Enter Department: ");
                String dept = sc.nextLine();
                employeeService.searchEmployeeByDepartment(dept);
                break;

            case 4:
                System.out.print("Enter Designation: ");
                String desig = sc.nextLine();
                employeeService.searchEmployeeByDesignation(desig);
                break;

            default:
                System.out.println("Invalid option");
        }
    }
}
