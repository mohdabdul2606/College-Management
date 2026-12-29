package Admin;
import java.io.*;
import java.util.*;

public class Admin{
    public void adminLogin() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Admin Username: ");
    String username = sc.next();

    System.out.print("Enter Admin Password: ");
    String password = sc.next();

    try {
        File file = new File("src/validate.txt");
        Scanner reader = new Scanner(file);

        boolean valid = false;

        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            String[] data = line.split(",");

            if (data.length == 2 &&
                data[0].equals(username) &&
                data[1].equals(password)) {
                valid = true;
                break;
            }
        }

        reader.close();

        if (valid) {
            System.out.println("----- Welcome Admin -----");
            helloAdmin();

        } else {
            System.out.println("Invalid Username or Password!");
        }

    } catch (FileNotFoundException e) {
        System.out.println("validate.txt not found!");
    }
}
void helloAdmin(){
    System.out.println("\n1. Student management \n2. Staff management \n3. Fee management \n4. Marks Details");
    Scanner sc = new Scanner(System.in);
    int choice = sc.nextInt();
    switch (choice) {
        case 1:
            Student s = new Student();
            s.studentManage();
            break;
        case 2:
            Staff staff = new Staff();
            staff.staffManagement();
            break;
        case 3:
            //fee Management;
            Fee fee = new Fee();
            fee.feeManagement();
            break;
        case 4:
            //Marks details
            Marks mark = new Marks();
            mark.marksManagement();
            break;
        default:
            System.out.println("Invalid Choice");;
    }
}
}