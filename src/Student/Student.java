package Student;
import java.io.*;
import java.util.*;
public class Student{
    public void studentLogin(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student Id");
        String id = sc.next();
        System.out.println("Enter PassWord");
        String pass = sc.next();
        try {
            File file = new File("data/Student/studentlist.txt");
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
                String password = data[6];
                if(idd.equals(id) && password.equals(pass)){
                    isFound = true;
                    br.close();
                    System.out.println("Login Successfull");
                    helloStudent(idd,sc);
                    return;
                }
            }
            br.close();
            if(!isFound){
                System.out.println("Invalid Student Details");
            }
        } catch (Exception e) {
            System.out.println("Error :  Invalid Student Details"+e.getMessage());
        }
    }
    void helloStudent(String id, Scanner sc){
        while (true) {  
            System.out.println("----- STUDENT HOME SCREEN ----- \n1. View Salary Payments \n2. View My Details \n3. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    viewMyMarks(id);
                    break;
                case 2 :
                    viewMyPayments(id);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid Choice !!");
            }
       }
    }
    void viewMyMarks(String id){
        try {
            File file = new File("data/Student/MarksDetails.txt");

            if(!file.exists()){
                System.out.println("No Marks Records Found");
                return;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            boolean isFound = false;
            while((line = br.readLine()) != null){
                String data[] = line.split(",");
                if(data.length < 10){
                    continue;
                }
                if(data[0].equals(id)){
                    isFound = true;
                    int backlogs = 0;

                    System.out.println("\n----- SEMESTER " + data[1] + " MARKS -----");
                    System.out.println("Subject 1 : " + data[2]);
                    System.out.println("Subject 2 : " + data[3]);
                    System.out.println("Subject 3 : " + data[4]);
                    System.out.println("Subject 4 : " + data[5]);
                    System.out.println("Subject 5 : " + data[6]);
                    System.out.println("Subject 6 : " + data[7]);
                    System.out.println("Lab 1     : " + data[8]);
                    System.out.println("Lab 2     : " + data[9]);

                    for(int i=2; i<10; i++){
                        if(Integer.parseInt(data[i]) < 40){
                            backlogs++;
                        }
                    }

                    System.out.println("Total Backlogs: " + backlogs);
                    System.out.println("-----------------------------");
                }
            }

            br.close();
            if(!isFound){
                System.out.println("No Marks Entered");
            }
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    void viewMyPayments(String id){
        try {
            File file = new File("data/Student/studentfee.txt");

            if(!file.exists()){
                System.out.println("No Payments Found");
                return;
            }

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            boolean isFound = false;
            System.out.println("----- MY PAYMENT HISTORY -----");

            while((line = br.readLine()) != null){
                String data[] = line.split(",", -1);
                if(data.length < 7){
                    continue;
                }

                if(data[0].equals(id)){
                    isFound = true;
                    System.out.println("\nTransaction ID : " + data[5]);
                    System.out.println("Transport Due  : " + data[1]);
                    System.out.println("Lab Fee Due    : " + data[2]);
                    System.out.println("Library Due    : " + data[3]);
                    System.out.println("Tuition Due    : " + data[4]);
                    System.out.println("Transaction Time: " + data[6]);
                    System.out.println("-----------------------------");
                }
            }

            br.close();

            if(!isFound){
                System.out.println("No Payments Found");
            }

        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}