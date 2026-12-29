package Admin;
import java.io.*;
import java.util.*;
public class Student{
    static Node head = null;
    void studentManage(){
        head = null;
        loadStudent();
        while (true) { 
            System.out.println("-----STUDENT MANAGEMENT-----");
            System.out.println(" 1. ADD STUDENT \n 2. MODIFY STUDENT DATA \n 3. DELETE STUDENT DATA \n 4. DISPLAY EXISTING DATA \n 5. SEARCH EXISTING DATA \n 6. SAVE AND EXIT \n 7. EXIT");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Add Student details");
                    System.out.println("Enter id");
                    String id = sc.next();
                    System.out.println("Enter FirstName");
                    String firstname = sc.next();
                    System.out.println("Enter LastName");
                    String lastname = sc.next();
                    System.out.println("Enter Branch");
                    String branch = sc.next();
                    System.out.println("Enter Year");
                    int year = sc.nextInt();
                    System.out.println("Enter Contact");
                    String contact = sc.next();
                    System.out.println("Enter PassWord");
                    String password = sc.next();
                    add(id, firstname, lastname, branch, year, contact, password);
                    break;
                case 2:
                    System.out.print("Enter Student id to Modify: ");
                    String iid = sc.next();
                    modify(iid,sc);
                    break;
                case 3:
                    System.out.print("Enter Student id to Delete: ");
                    String ad = sc.next();
                    delete(ad);
                    break;
                case 4:
                    display();
                    break;
                case 5: 
                    searchData(sc);
                    break;
                case 6:
                    saveandexit();
                    return;
                case 7:
                    return;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
    }
    void add(String id,String firstname,String lastname,String branch ,int year,String contact, String password){
        if(head != null){
            boolean dup = search(id);
            if(dup){
                System.out.print("Duplicate id Found !!");
                return;
            }
        }
        if (!contact.matches("[0-9]{10}")){
            System.out.println("Invalid Contact Number");
            return;
        }
        Node newNode = new Node(id,firstname,lastname,branch,year,contact,password);
        if (head == null){
            head = newNode;
            return;
        }
        newNode.next =head;
        head = newNode;
    }
    void modify(String id,Scanner sc){
        Node temp = head;
        while(temp != null){
            if(temp.id.equals(id)){
                break;
            }
            temp = temp.next;
        }
        if(temp == null){
            System.out.print("Student id Not Found !!");
            return;
        }
        System.out.println("Update:");
        System.out.print("1.Firstname \n 2.LastName\n 3.id \n 4.branch \n 5.year \n 6.contact \n 7.Password");
        int x = sc.nextInt();

        switch(x){
            case 1 :
                System.out.println("Enter your FirstName ");
                String fname = sc.next();
                temp.firstname =fname;
                break;
            case 2:
                System.out.println("Enter Your LastName ");
                String lname = sc.next();
                temp.lastname = lname;
                break;
            case 3:
                System.out.println("Enter Your id ");
                String i = sc.next();
                boolean dup = search(i);
                if(dup){
                    System.out.print("Duplicate id Found !!");
                    return;
                }
                temp.id = i;
                break;
            case 4:
                System.out.println("Enter your branch ");
                String br = sc.next();
                temp.branch = br;
                break;
            case 5:
                System.out.print("Enter Your year ");
                int yr = sc.nextInt();
                temp.year = yr;
                break;
            case 6:
                System.out.print("Enter Contact Number ");
                String conct = sc.next();
                 if (!conct.matches("[0-9]{10}")){
                    System.out.println("Invalid Contact Number");
                    return;
                }
                temp.contact = conct;
                break;
            case 7:
                System.out.println("Enter Your password ");
                String pass = sc.next();
                temp.password = pass;
                break;
            default:
                System.out.print("Invalid Choice");
                break;
        }

    }
    void delete(String id){
        if(head == null){
            System.out.print("No student found");
            return;
        }
        Node temp = head;
        Node prev = null;
        while(temp != null){
            if(temp.id.equals(id)){
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        if(temp == null){
            System.out.print("No student found");
            return;
        }
        if(temp == head){
            head = head.next;
        }else{
            prev.next = temp.next;
        }
        System.out.println("Student "+id+" Deleted");
    }
    void display(){
        if(head == null){
            System.out.print("No student data found");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.println("1.FirstName "+temp.firstname);
            System.out.println("2.LastName "+temp.lastname);
            System.out.println("3.Id "+temp.id);
            System.out.println("4.Branch "+temp.branch);
            System.out.println("5.Year "+temp.year);
            System.out.println("6.Contact "+temp.contact);
            System.out.println("7.Password "+temp.password);

            temp = temp.next;
        }
    }

    boolean search(String id){
        if(head == null){
            return false;
        }
        Node temp = head;
        while(temp != null){
            if(temp.id.equals(id)){
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    void searchData(Scanner sc){
        if(head == null){
            System.out.println("No data exits");
            return;
        }
        System.out.println("Search By ");
        System.out.println("1.Branch Wise \n2.Year Wise \n3.Branch and YearWise \n4.RollNo Wise");
        int choice = sc.nextInt();
        boolean found = false;
        switch (choice) {
            case 1:
                System.out.print("Enter Branch ");
                String bran = sc.next();
                Node temp = head;
                while(temp != null){
                    if(temp.branch.equals(bran)){
                        found = true;
                        displayNode(temp);
                    }
                    temp = temp.next;
                }
                break;
            case 2:
                System.out.print("Enter Year ");
                int yr = sc.nextInt();
                temp = head;
                 while(temp != null){
                    if(temp.year == yr){
                        found = true;
                       displayNode(temp);
                    }
                    temp = temp.next;
                }
                break;
            case 3:
                System.out.print("Enter Branch ");
                String br = sc.next();
                System.out.print("Enter Year ");
                int yrr = sc.nextInt();
                temp = head;
                while(temp != null){
                    if(temp.branch.equals(br) && temp.year == yrr){
                        found = true;
                        displayNode(temp);
                    }
                    temp = temp.next;
                }
                break;
            case 4:
                System.out.print("Enter ID ");
                String id = sc.next();
                temp = head;
                while(temp != null){
                    if(temp.id.equals(id)){
                        found = true;
                      displayNode(temp);
                    }
                    temp = temp.next;
                }
                break;
            default:
                System.out.println("Invalid Choice");
                break;
        }
        if(!found){
            System.out.println("No student found");
        }   
    }
    void displayNode(Node temp){
        System.out.println("1.FirstName "+temp.firstname);
        System.out.println("2.LastName "+temp.lastname);
        System.out.println("3.Id "+temp.id);
        System.out.println("4.Branch "+temp.branch);
        System.out.println("5.Year "+temp.year);
        System.out.println("6.Contact "+temp.contact);
        System.out.println("7.Password "+temp.password);
    } 
    void saveandexit() {
        try {
            File file = new File("data/Student/studentlist.txt");

            // Create parent directories if they don't exist
            file.getParentFile().mkdirs();

            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);

            Node temp = head;
            while (temp != null) {
                pw.println(temp.id+","+temp.firstname+","+temp.lastname+","+temp.branch+"," +temp.year+","+temp.contact+","+temp.password);
                temp = temp.next;
            }

            pw.close();
            System.out.println("Student Data Saved Successfully!");

        } catch (IOException e) {
            System.out.println("Error saving student data!");
        }
    }
    void loadStudent(){
        try {
            File file = new File("data/Student/studentlist.txt");
            if(!file.exists()){
                System.out.print("No File Found");
                return;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while((line = br.readLine()) != null){
                String data[] = line.split(",");
                String id = data[0];
                String firstname = data[1];
                String lastname = data[2];
                String branch = data[3];
                int year = Integer.parseInt(data[4]);
                String contact = data[5];
                String password = data[6];
                add(id, firstname, lastname, branch, year, contact, password);
            }
            br.close();
            System.out.println("Student data Loaded Sucessfully");
        } catch (Exception e) {
            System.out.println("Error While Loading Student data"+e.getMessage());
        }
    }
    public static void main(String[] args) {
       
    }
}
class Node{
    String id;
    String firstname;
    String lastname;
    String branch;
    int year;
    String contact;
    String password;
    Node next;

    Node(String id,String firstname,String lastname,String branch ,int year,String contact, String password) {
        this.id = id;
        this.firstname = firstname;
        this. lastname = lastname;
        this.branch = branch;
        this.year = year;
        this.contact = contact;
        this.password = password;
        next = null;
    }
}