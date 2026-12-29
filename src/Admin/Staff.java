package Admin;
import java.io.*;
import java.util.*;
public class Staff{
    static StaffNode head = null;
    static SalaryNode salaryHead = null;
    void staffManagement(){
        head = null;
        salaryHead = null;

        loadStaff();
        loadReceipt();
        Scanner sc = new Scanner(System.in);
        while (true) { 
            System.out.println("-----STAFF MANAGEMENT----");
            System.out.println("1. Add Staff \n2. Make Salary Payment \n3. Display Staff Info \n4. Display Salary Info \n5.Save Satff Details \n6. Save Staff Salary Deails \n7.Remove Staff Details \n8. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Add Staff details");
                    System.out.println("Enter id");
                    String id = sc.next();
                    System.out.println("Enter Name");
                    String name = sc.next();
                    System.out.println("Enter Branch");
                    String branch = sc.next();
                    System.out.println("Enter Designation");
                    String designation = sc.next();
                    System.out.println("Enter Salary");
                    float salary = sc.nextFloat();
                    System.out.println("Enter PassWord");
                    String password = sc.next();
                    addStaff(id,name,branch,designation,salary,password);
                    break;
                case 2:
                    //make payment
                    paySalary(sc);
                    break;
                case 3:
                    //display satff
                    display();
                    break;
                case 4:
                    //display salary
                    displaySalary();
                    break;
                case 5:
                    //Save staff details
                    staffSave();
                    break;
                case 6:
                    //save Salary details
                    saveReceipt();
                    break;
                case 7:
                    removeStaff(sc);
                    //Remove staff details
                    break;
                case 8:
                    //exit;
                    return;
                default:
                    System.out.println("Invalid Choice");
            }  
        }
    }
    
    void addStaff(String id,String name,String branch,String designation,float salary,String password){
        if(head != null){
            boolean dup = search(id);
            if(dup){
                System.out.print("Duplicate id Found !!");
                return;
            }
        }

        StaffNode newNode = new StaffNode(id,name,branch,designation,salary,password);
        if (head == null){
            head = newNode;
            return;
        }
        newNode.next =head;
        head = newNode;
    }
    boolean search(String id){
        if(head == null){
            return false;
        }
        StaffNode temp = head;
        while(temp != null){
            if(temp.id.equals(id)){
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
    void display(){
        if(head == null){
            System.out.println("No Staff details Found");
            return;
        }
        StaffNode temp = head;
        while(temp != null){
            System.out.println("Staff Id : " + temp.id);
            System.out.println("Name : " +temp.name);
            System.out.println("Branch : "+temp.branch);
            System.out.println("Designation : "+temp.designation);
            System.out.println("Salary : "+temp.salary);
            System.out.println("Password : "+temp.password);
            temp = temp.next;
        }
    }
    void paySalary(Scanner sc){
        System.out.print("Enter Staff ID");
        String id = sc.next();

        StaffNode temp = head;
        boolean isFound = false;
        
        while(temp != null){
            if(temp.id.equals(id)){
                isFound = true;
                break;
            }
            temp = temp.next;
        }
        if(!isFound){
            System.out.print("No Staff Id Found !!");
            return;
        }
        
        float sal = temp.salary;
        System.out.println("Enter Salary Month");
        String month = sc.next();
        System.out.println("Enter Loss Of Pay (LOP)");
        float lop = sc.nextFloat();
        float basic = sal;
        float hra = 0;
        float ta = 0;
        float tds = 0;
        float netSalary = basic + hra + ta - tds - lop;

        SalaryNode newNode = new SalaryNode(id, month, basic, hra, ta, tds, lop, netSalary);
        //Add First
        newNode.next = salaryHead;
        salaryHead = newNode;

    }
    void displaySalary(){
        if(salaryHead == null){
            System.out.println("No salary record found!!");
            return;
        }
        SalaryNode temp = salaryHead;
        while(temp != null){
            System.out.println("Staff id: "+temp.id);
            System.out.println("Salary Month: "+temp.month);
            System.out.println("Basic Salary: "+temp.basic);
            System.out.println("HRA: "+temp.hra);
            System.out.println("TA: "+temp.ta);
            System.out.println("TDS: "+temp.tds);
            System.out.println("LOP: "+temp.lop);
            System.out.println("Net Salary:" +temp.netSalary);
            temp = temp.next;
        }
    }
    void staffSave(){
        try {
            File file = new File("data/Staff/staff.txt");
            file.getParentFile().mkdirs();
            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);

            StaffNode temp = head;
            while(temp != null){
                pw.println(
                    temp.id +","+ temp.name+","+temp.branch+","+temp.designation+","+temp.salary+","+temp.password 
                );
                temp = temp.next;
            }
            pw.close();
            System.out.println("Staff Details Saved Successfully ");
        } catch (Exception e) {
            System.out.print("Error in Saving Staff Details"+e.getMessage());
        }
    }
    void saveReceipt(){
        try{
            File file = new File("data/Staff/receipt.txt");
            file.getParentFile().mkdirs();
            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);

            SalaryNode temp = salaryHead;
            while(temp != null){
                pw.println(temp.id+","+temp.month+","+temp.basic+","+temp.hra+","+temp.ta+","+temp.tds+","+temp.lop+","+temp.netSalary);
                temp = temp.next;
            }
            pw.close();
            System.out.println("Staff Salary Details Saved Successfully ");
        }catch(Exception e){
            System.out.print("Error in Saving StaffSalary Details"+e.getMessage());
        }
    }
    void loadStaff(){
        try {
            File file = new File("data/Staff/staff.txt");
            if(!file.exists()){
                System.out.println("No File Found");
                return;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while((line = br.readLine()) != null){
                String data[] = line.split(",");
                String id = data[0];
                String name = data[1];
                String branch = data[2];
                String designation = data[3];
                float salary = Float.parseFloat(data[4]);
                String password = data[5];

                addStaff(id, name, branch, designation, salary, password);
            }
            br.close();
            System.out.println("Staff details Load Successfully");
        } catch (Exception e) {
            System.out.println("Error :  Loading Staff Details"+e.getMessage());
        }
    }
    void loadReceipt(){
        try {
            File file = new File("data/Staff/receipt.txt");
            if(!file.exists()){
                System.out.println("No File Found");
                return;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while((line = br.readLine()) != null){
                String[]data = line.split(",");
                String id = data[0];
                String month = data[1];
                float basic = Float.parseFloat(data[2]);
                float hra = Float.parseFloat(data[3]);
                float ta = Float.parseFloat(data[4]); 
                float tds = Float.parseFloat(data[5]);
                float lop = Float.parseFloat(data[6]);
                float netSalary = Float.parseFloat(data[7]);
                SalaryNode newNode = new SalaryNode(id,month,basic,hra,ta,tds,lop,netSalary);
                newNode.next = salaryHead;
                salaryHead = newNode;
            }
            br.close();
            System.out.println("Staff Salary Details Saved Successfully");
        } catch (Exception e) {
            System.out.println("Error: Loading Staff Salary details"+e.getMessage());
        }
    }
    void removeStaff(Scanner sc){
        System.out.println("Enter Staff ID: ");
        String idd = sc.next();

        if(head == null){
            System.out.println("No Staff Record Found");
            return;
        }

        if(head.id.equals(idd)){
            head = head.next;
            System.out.print("Staff data Removed Successfully");
            return;
        }
        
        StaffNode temp = head;
        while(temp.next != null){
            if(temp.next.id.equals(idd)){
                temp.next = temp.next.next;
                System.out.print("Staff data Removed Successfully");
                return;
            }
            temp = temp.next;
        }
        System.out.print("No Staff data Found");

    }
    public static void main(String[] args) {
        
    }
}
class SalaryNode {
    String id;
    String month;
    float basic;
    float hra;
    float ta; 
    float tds;
    float lop;
    float netSalary;
    SalaryNode next;

    public SalaryNode(String id,String month ,float basic, float hra, float ta,float tds, float lop, float netSalary) {
        this.id = id;
        this.month = month;
        this.basic = basic;
        this.hra = hra;
        this.ta =ta;
        this.tds =tds;
        this.lop = lop; 
        this.netSalary = netSalary;
        next = null;
    }
    
}
class StaffNode {
    String id;
    String name; 
    String branch; 
    String designation; 
    float salary; 
    String password;
    StaffNode next;
    StaffNode(String id,String name,String branch,String designation,float salary ,String password){
        this.id = id;
        this.name = name; 
        this.branch = branch; 
        this.designation = designation; 
        this.salary = salary; 
        this.password = password;
        next = null;
    }
}