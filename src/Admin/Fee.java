package Admin;
import java.io.*;
import java.util.*;
public class Fee{
    void feeManagement(){
        loadFees();
        while (true) { 
            System.out.println("-----Fee Management-----");
            System.out.println("\n1. Make Payment \n2.View History \n3. Display Dues \n4. Display All Dues \n5. Exit");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    makePayment(sc);
                    break;
                case 2:
                    //View History
                    viewHistory(sc);
                    break;
                case 3:
                    //Dues
                    displayDues(sc);
                    break;
                case 4:
                    //Display
                    displayAllDues();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    void loadFees() {
        head = null;
        FeeNode tail = null;

        try {
            File file = new File("data/Student/studentfee.txt");
            if (!file.exists()) {
                System.out.println("No File Found");
                return;
            }

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String studId = data[0];
                int transportFee = Integer.parseInt(data[1]);
                int labFee = Integer.parseInt(data[2]);
                int libraryFee = Integer.parseInt(data[3]);
                int tuitionFee = Integer.parseInt(data[4]);
                int transactionId = Integer.parseInt(data[5]);
                String transactionTime = data[6];

                FeeNode newNode = new FeeNode(studId, transportFee, labFee, libraryFee,tuitionFee, transactionId, transactionTime);

                if (head == null) {
                    head = newNode;
                    tail = newNode;
                } else {
                    tail.next = newNode;
                    tail = newNode;
                }
            }
            br.close();
            System.out.println("Fee Details Loaded Successfully");

        } catch (Exception e) {
            System.out.println("Error Found: " + e.getMessage());
        }
    }
    void addFee(String studId,int transportFee,int labFee,int libraryFee,int tuitionFee,int transactionId,String transactionTime){
        FeeNode newNode = new FeeNode(studId, transportFee, labFee, libraryFee, tuitionFee, transactionId, transactionTime);
        if(head == null){
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }
    void makePayment(Scanner sc){
        System.out.println("Enter Student Id: ");
        String id = sc.next();

        if(!rollnoexist(id)){
            System.out.println("No Student Records Found!!");
            return;
        }

        FeeNode temp = searchLatestFee(id);
        if(temp == null) {
            System.out.println("First Fee Payment");
            temp = new FeeNode(id, 10000, 5000, 2000, 25000, 0, "Initial");
            addFee(id, 10000, 5000, 2000, 25000, 0, "Initial");
            temp = head;
        }
        int transport = temp.transportFee;
        int lab = temp.labFee;
        int library = temp.libraryFee;
        int tuition = temp.tuitionFee;
        System.out.println("Transport Fee Due: " + transport);
        System.out.println("Lab Fee Due: " + lab);
        System.out.println("Library Fee Due: " + library);
        System.out.println("Tuition Fee Due: " + tuition);

        System.out.println("\nSelect Fee Category:");
        System.out.println("1. Transport Fee");
        System.out.println("2. Lab Fee");
        System.out.println("3. Library Fee");
        System.out.println("4. Tuition Fee");
        int choice = sc.nextInt();

        System.out.println("Enter Payment Amount:");
        int amount = sc.nextInt();

        if(amount <= 0) {
            System.out.println("Invalid Payment Amount");
            return;
        }
        switch (choice) {
            case 1:
                if(amount > temp.transportFee){
                    System.out.println("Amount Exceeds Due");
                    return;
                }
                transport -= amount;
                break;
            case 2:
                if(amount > temp.labFee){
                    System.out.println("Amount Exceeds Due");
                    return;
                }
                lab -= amount;
                break;
            case 3:
                if(amount > temp.libraryFee){
                    System.out.println("Amount Exceeds Due");
                    return;
                }
                library -= amount;
                break;
            case 4:
                if(amount > temp.tuitionFee){
                    System.out.println("Amount Exceeds Due");
                    return;
                }
                tuition -= amount;
                break;
            default:
                System.out.println("Invalid Choice !!");
                return;
        }
        int transactionId = temp.transactionId + 1;
        String transactionTime = java.time.LocalDateTime.now().toString();
        addFee(id, transport, lab, library, tuition, transactionId, transactionTime);
        saveFees();
        System.out.println("Payment Successful");
    }
    void displayDues(Scanner sc){
        System.out.println("Enter Student Id: ");
        String id = sc.next();
        if(!rollnoexist(id)){
            System.out.println("No Student Records Found!!");
            return;
        }
        FeeNode temp = head;
        while(temp != null){
            if(temp.studId.equals(id)){
                break;
            }
            temp = temp.next;
        }
        if(temp == null) {
            System.out.println("No Fee Record Found");
            return;
        }
        System.out.println("Transport Fee Due: "+temp.transportFee);
        System.out.println("Lab Fee Due: "+temp.labFee);
        System.out.println("Library Fee Due: "+temp.libraryFee);
        System.out.println("Tuition Fee Due: "+temp.tuitionFee);
    }
    void displayAllDues() {
        if(head == null) {
            System.out.println("No Fee Record Found");
            return;
        }

        HashSet<String> seen = new HashSet<>();
        FeeNode temp = head;
        boolean hasDues = false;

        while(temp != null) {
            if(!seen.contains(temp.studId)) { //skips older transactions
                seen.add(temp.studId);
                if(temp.transportFee > 0 || temp.labFee > 0 || temp.libraryFee > 0 || temp.tuitionFee > 0) {
                    hasDues = true;
                    System.out.println("\nStudent Id: " + temp.studId);
                    System.out.println("Transport Fee Due: " + temp.transportFee);
                    System.out.println("Lab Fee Due: " + temp.labFee);
                    System.out.println("Library Fee Due: " + temp.libraryFee);
                    System.out.println("Tuition Fee Due: " + temp.tuitionFee);
                }
            }
            temp = temp.next;
        }
        if(!hasDues) {
            System.out.println("No Pending Dues Found");
        }
    }
    void viewHistory(Scanner sc) {
        System.out.println("-----View Fee History-----");
        System.out.println("1. Roll Number Wise");
        System.out.println("2. Transaction ID Wise");
        System.out.println("3. Category Wise");
        System.out.println("4. Exit");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                rollNoWise(sc);
                break;
            case 2:
                transactionWise(sc);
                break;
            case 3:
                categoryWise(sc);
                break;
            case 4:
                //Exit
                return;
            default:
                System.out.println("Invalid Choice !!");
                return;
        }
    }
    void rollNoWise(Scanner sc){
        System.out.println("Enter Student ID: ");
        String id = sc.next();

        FeeNode temp = head;
        boolean isFound = false;
        while(temp !=  null){
            if(temp.studId.equals(id)){
                isFound = true;
                System.out.println("\nStudent Id: " + temp.studId);
                System.out.println("Transport Fee Due: " + temp.transportFee);
                System.out.println("Lab Fee Due: " + temp.labFee);
                System.out.println("Library Fee Due: " + temp.libraryFee);
                System.out.println("Tuition Fee Due: " + temp.tuitionFee);
                System.out.println("Transaction Id:" +temp.transactionId);
                System.out.println("Transaction Time: "+temp.transactionTime);
            }
            temp = temp.next;
        }
        if(!isFound){
            System.out.println("No Record Found");
        }
    }
    void transactionWise(Scanner sc){
        System.out.println("Enter Student ID: ");
        String id = sc.next();
        System.out.println("Enter Transaction Id:");
        int transId = sc.nextInt();

        FeeNode temp = head;
        boolean isFound = false;
        while(temp !=  null){
            if(temp.studId.equals(id) && temp.transactionId == transId){
                isFound = true;
                System.out.println("\nStudent Id: " + temp.studId);
                System.out.println("Transport Fee Due: " + temp.transportFee);
                System.out.println("Lab Fee Due: " + temp.labFee);
                System.out.println("Library Fee Due: " + temp.libraryFee);
                System.out.println("Tuition Fee Due: " + temp.tuitionFee);
                System.out.println("Transaction Id:" +temp.transactionId);
                System.out.println("Transaction Time: "+temp.transactionTime);
            }
            temp = temp.next;
        }
        if(!isFound){
            System.out.println("No Record Found");
        }
    }
    void categoryWise(Scanner sc) {
        System.out.println("Select Fee Category:");
        System.out.println("1. Transport Fee");
        System.out.println("2. Lab Fee");
        System.out.println("3. Library Fee");
        System.out.println("4. Tuition Fee");

        int choice = sc.nextInt();

        if(choice < 1 || choice > 4) {
            System.out.println("Invalid Choice !!");
            return;
        }

        FeeNode temp = head;
        boolean isFound = false;
        while(temp != null) {
            FeeNode prev = temp.next;
            while(prev != null && !prev.studId.equals(temp.studId)) {
                prev = prev.next;
            }

            if(prev != null) {
                int currentDue = 0;
                int previousDue = 0;

                switch(choice) {
                    case 1:
                        currentDue = temp.transportFee;
                        previousDue = prev.transportFee;
                        break;
                    case 2:
                        currentDue = temp.labFee;
                        previousDue = prev.labFee;
                        break;
                    case 3:
                        currentDue = temp.libraryFee;
                        previousDue = prev.libraryFee;
                        break;
                    case 4:
                        currentDue = temp.tuitionFee;
                        previousDue = prev.tuitionFee;
                        break;
                }
                if(currentDue < previousDue) {
                    isFound = true;

                    System.out.println("\nStudent ID: " + temp.studId);
                    System.out.println("Transaction ID: " + temp.transactionId);
                    System.out.println("Amount Paid: " + (previousDue - currentDue));
                    System.out.println("Remaining Due: " + currentDue);
                    System.out.println("Transaction Time: " + temp.transactionTime);
                }
            }
            temp = temp.next;
        }

        if (!isFound) {
            System.out.println("No Transactions Found");
        }
    }
    void saveFees(){
        try {
            File file = new File("data/Student/studentfee.txt");
            file.getParentFile().mkdirs();
            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);

            FeeNode temp = head;
            while(temp != null){
                pw.println(temp.studId+","+temp.transportFee+","+temp.labFee+","+temp.libraryFee+","+temp.tuitionFee+","+temp.transactionId+","+temp.transactionTime);
                temp = temp.next;
            }
            pw.close();
            System.out.println("Fee Details Saved Successfully");
        } catch (Exception e) {
            System.out.println("Error Occured While Saving Fees Details"+e.getMessage());
        }
    }
    boolean rollnoexist(String id){
        try {
            File file = new File("data/Student/studentlist.txt");
            if(!file.exists()){
                System.out.println("No File Found");
                return false;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while((line = br.readLine()) != null){
                String []data = line.split(",");
                if(id.equals(data[0])){
                    br.close();
                    return true;
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.print("Error Found"+e.getMessage());
        }
        return false;
    }
    FeeNode searchLatestFee(String studId) {
        FeeNode temp = head;

        while(temp != null) {
            if(temp.studId.equals(studId)) {
                return temp;
            }
            temp = temp.next;
        }

        return null;
    }
    static FeeNode head = null;
    public static void main(String[] args) {
        
    }
}
class FeeNode{
    String studId;
    int transportFee;
    int labFee;
    int libraryFee;
    int tuitionFee;
    int transactionId;
    String transactionTime;
    FeeNode next;

    FeeNode( String studId,int transportFee,int labFee,int libraryFee,int tuitionFee,int transactionId,String transactionTime){
        this.studId = studId;
        this.transportFee = transportFee;
        this.labFee = labFee;
        this.libraryFee = libraryFee;
        this.tuitionFee = tuitionFee;
        this.transactionId = transactionId;
        this.transactionTime = transactionTime;
        next = null;
    }
    
}