package Staff;
import java.io.*;
import java.util.*;
public class Staff{
    public void staffLogin(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Staff Id");
        String id = sc.next();
        System.out.println("Enter PassWord");
        String pass = sc.next();
        try {
            File file = new File("data/Staff/staff.txt");
            if(!file.exists()){
                System.out.println("No File Found");
                return;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            boolean isFound = false;
            while((line = br.readLine()) != null){
                String data[] = line.split(",");
                String idd = data[0];
                String password = data[5];
                if(idd.equals(id) && password.equals(pass)){
                    isFound = true;
                    br.close();
                    System.out.println("Login Successfull");
                    helloStaff(idd,sc);
                    return;
                }
            }
            br.close();
            if(!isFound){
                System.out.println("Invalid Staff Details");
            }
        } catch (Exception e) {
            System.out.println("Error :  Invalid Staff Details"+e.getMessage());
        }
    }
    void helloStaff(String id,Scanner sc){
       while (true) {  
            System.out.println("----- STAFF HOME SCREEN ----- \n1. View Salary Payments \n2. View My Details \n3. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    viewMySalary(id);
                    break;
                case 2 :
                    viewMyDetails(id);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid Choice !!");
            }
       }
    }
    void viewMySalary(String id){
        try {
            File file = new File("data/Staff/receipt.txt");

            if(!file.exists()){
                System.out.println("No Salary Payments Done");
                return;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            boolean isFound = false;

            System.out.println("----- MY SALARY DETAILS -----");

            while((line = br.readLine()) != null){
                String data[] = line.split(",");

                if(data[0].equals(id)){
                    isFound = true;
                    System.out.println("Month       : " + data[1]);
                    System.out.println("Basic Salary: " + data[2]);
                    System.out.println("HRA         : " + data[3]);
                    System.out.println("TA          : " + data[4]);
                    System.out.println("TDS         : " + data[5]);
                    System.out.println("Loss of Pay : " + data[6]);
                    System.out.println("Net Salary  : " + data[7]);
                    System.out.println("-----------------------------");
                }
            }
            br.close();

            if(!isFound){
                System.out.println("No Salary Payments Done");
            }

        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    void viewMyDetails(String id){
        try {
            File file = new File("data/Staff/staff.txt");

            if(!file.exists()){
                System.out.println("No Staff File Found");
                return;
            }

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            boolean isFound = false;

            while((line = br.readLine()) != null){
                String data[] = line.split(",");

                if(data[0].equals(id)){
                    isFound = true;
                    System.out.println("----- MY DETAILS -----");
                    System.out.println("Staff ID    : " + data[0]);
                    System.out.println("Name        : " + data[1]);
                    System.out.println("Branch      : " + data[2]);
                    System.out.println("Designation : " + data[3]);
                    System.out.println("Salary      : " + data[4]);
                    break;
                }
            }

            br.close();

            if(!isFound){
                System.out.println("Staff Details Not Found");
            }

        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}