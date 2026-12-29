import Admin.Admin;
import Staff.Staff;
import Student.Student;
import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) { 
            System.out.println("----COLLEGE MANAGEMENT SYSTEM-----");
            System.out.println("1.Admin \n2.Staff \n3.Student\n4.Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    Admin admin = new Admin();
                    admin.adminLogin();
                    break;
                case 2:
                    Staff staff = new Staff();
                    staff.staffLogin();
                    break;
                case 3:
                    Student st = new Student();
                    st.studentLogin();
                    break;
                case 4:
                    System.out.print("Thank You");
                    return;
                default:
                    System.out.print("Invalid choice");
            }
        }
    }
}