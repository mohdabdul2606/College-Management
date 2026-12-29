package Admin;
import java.io.*;
import java.util.*;
public class Marks{
    static MarksNode head = null;
    void marksManagement(){
        Scanner sc = new Scanner(System.in);
        while (true) { 
            System.out.println("----- Marks Management -----");
            System.out.println("1. Add Marks \n2. Search Marks by Roll Number \n3. Search Marks by Semester \n4. Save Marks \n5. Display Backlogs \n6. Exit ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter Student Marks Details");
                    System.out.println("Enter Student Id: ");
                    String stuid = sc.next();
                    System.out.println("Enter Semester: ");
                    int sem = sc.nextInt();
                    System.out.println("Enter Subject 1 Marks: ");
                    int subj1 = sc.nextInt();
                    System.out.println("Enter Subject 2 Marks: ");
                    int subj2 = sc.nextInt();
                    System.out.println("Enter Subject 3 Marks: ");
                    int subj3 = sc.nextInt();
                    System.out.println("Enter Subject 4 Marks: ");
                    int subj4 = sc.nextInt();
                    System.out.println("Enter Subject 5 Marks: ");
                    int subj5 = sc.nextInt();
                    System.out.println("Enter Subject 6 Marks: ");
                    int subj6 = sc.nextInt();
                    System.out.println("Enter Lab 1 Marks: ");
                    int lab1 = sc.nextInt();
                    System.out.println("Enter Lab 2 Marks: ");
                    int lab2 = sc.nextInt();
                    addMarks(stuid, sem, subj1, subj2, subj3, subj4, subj5, subj6, lab1, lab2);
                    break;
                case 2:
                    //search by roll
                    System.out.println("Enter Student Id: ");
                    String id = sc.next();
                    searchMarksbyRollno(id);
                    break;
                case 3:
                    //search by sem
                    System.out.println("Enter Semester: ");
                    int semm = sc.nextInt();
                    searchMarksbySem(semm);
                    break;
                case 4:
                    // save 
                    saveMarks();
                    break;
                case 5:
                    //display backlog
                    displayBacklog();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
    void addMarks(String studId,int sem,int subj1,int subj2,int subj3,int subj4,int subj5,int subj6,int lab1,int lab2){
        //No student record found
        if(!rollnoexist(studId)){
            System.out.println("Student ID Not Found");
            return;
        }
        //Already Sem Marks exists
        if(head != null){
            MarksNode temp = head;
            while(temp != null){
                if(temp.studId.equals(studId) && temp.sem == sem){
                    System.out.println("Marks Already Exist for this Semester");
                    return;
                }
                temp = temp.next;
            }
        }

        MarksNode newNode = new MarksNode(studId, sem, subj1, subj2, subj3, subj4, subj5, subj6, lab1, lab2);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode; 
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
    void searchMarksbyRollno(String id){
        if(head == null){
            System.out.println("No Marks Records Found");
            return;
        }

        MarksNode temp = head;
        boolean isFound= false;
        while(temp != null){
            if(temp.studId.equals(id)){
                isFound = true;
                System.out.println("Semester:"+temp.sem);
                System.out.println("Subject 1 Mark:"+temp.subj1);
                System.out.println("Subject 2 Mark:"+temp.subj2);
                System.out.println("Subject 3 Mark:"+temp.subj3);
                System.out.println("Subject 4 Mark:"+temp.subj4);
                System.out.println("Subject 5 Mark:"+temp.subj5);
                System.out.println("Subject 6 Mark:"+temp.subj6);
                System.out.println("Lab 1 Mark:"+temp.lab1);
                System.out.println("Lab 2 Mark:"+temp.lab2);
            }
            temp = temp.next;
        }
        if(!isFound){
            System.out.println("No Marks Records Found For id" +id);
            return;
        }
    }
    void searchMarksbySem(int sem){
        if(head == null){
            System.out.println("No Marks Records Found");
            return;
        }
        MarksNode temp = head;
        boolean isFound = false;
        while(temp != null){
            if(temp.sem == sem){
                isFound = true;
                System.out.println("Student Id: "+temp.studId);
                System.out.println("Semester:"+temp.sem);
                System.out.println("Subject 1 Mark:"+temp.subj1);
                System.out.println("Subject 2 Mark:"+temp.subj2);
                System.out.println("Subject 3 Mark:"+temp.subj3);
                System.out.println("Subject 4 Mark:"+temp.subj4);
                System.out.println("Subject 5 Mark:"+temp.subj5);
                System.out.println("Subject 6 Mark:"+temp.subj6);
                System.out.println("Lab 1 Mark:"+temp.lab1);
                System.out.println("Lab 2 Mark:"+temp.lab2);
            }
            temp = temp.next;
        }
        if(!isFound){
            System.out.println("No Marks Record Found For sem"+sem);
            return;
        }
        System.out.println("All Marks Records Displayed for sem"+sem);
    }
    void saveMarks(){
        try {
            File file = new File("data/Student/MarksDetails.txt");
            file.getParentFile().mkdirs();
            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);

            MarksNode temp = head;
            while(temp != null){
                pw.println(temp.studId+","+temp.sem+","+temp.subj1+","+temp.subj2+","+temp.subj3+","+temp.subj4+","+temp.subj5+","+temp.subj6+","+temp.lab1+","+temp.lab2);
                temp = temp.next;
            }
            pw.close();
            System.out.println("Marks Details Saved Successfully");
        } catch (Exception e) {
            System.out.println("Error Occured While Saving Marks"+e.getMessage());
        }
    }
    void loadMarks(){
        try {
            File file = new File("data/Student/MarksDetails.txt");
            if(!file.exists()){
                System.out.println("No File Found");
                return;
            }
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while((line = br.readLine()) != null){
                String []data = line.split(",");
                String id = data[0];
                int sem = Integer.parseInt(data[1]);
                int subj1 = Integer.parseInt(data[2]);
                int subj2 = Integer.parseInt(data[3]);
                int subj3 = Integer.parseInt(data[4]);
                int subj4 = Integer.parseInt(data[5]);
                int subj5 = Integer.parseInt(data[6]);
                int subj6 = Integer.parseInt(data[7]);
                int lab1 = Integer.parseInt(data[8]);
                int lab2 = Integer.parseInt(data[9]);
                addMarks(id, sem, subj1, subj2, subj3, subj4, subj5, subj6, lab1, lab2);
            }
            br.close();
            System.out.println("Marks Details Loaded Successfully");
        } catch (Exception e) {
            System.out.print("Error Found"+e.getMessage());
        }
    }
    void displayBacklog(){
        if(head == null){
            System.out.println("No Marks Record Found");
            return;
        }
        MarksNode temp = head;
        boolean isFound = false;
        while(temp != null){
            if(temp.subj1 < 40||temp.subj2 < 40 || temp.subj3 < 40 || temp.subj4 < 40 || temp.subj5 < 40 || temp.subj6 < 40 || temp.lab1 < 40 || temp.lab2 < 40){
                isFound = true;
                System.out.println("Student ID: "+temp.studId);
                System.out.println("Semester: "+temp.sem);
                if(temp.subj1 < 40){
                    System.out.println("Subject 1: "+temp.subj1);
                }if(temp.subj2 < 40){
                    System.out.println("Subject 2: "+temp.subj2);
                }if(temp.subj3 < 40){
                    System.out.println("Subject 3: "+temp.subj3);
                }if(temp.subj4 < 40){
                    System.out.println("Subject 4: "+temp.subj4);
                }if(temp.subj5 < 40){
                    System.out.println("Subject 5: "+temp.subj5);
                }if(temp.subj6 < 40){
                    System.out.println("Subject 6: "+temp.subj6);
                }if(temp.lab1 < 40){
                    System.out.println("Lab 1: "+temp.lab1);
                }if(temp.lab2 < 40){
                    System.out.println("Lab 2: "+temp.lab2);
                }
            }
            temp = temp.next;
        }
        if(!isFound){
            System.out.println("No Student with Backlog");
            return;
        }
    }
    public static void main(String[] args) {
        
    }
}
class MarksNode{
    String studId ;
    int sem;
    int subj1;
    int subj2;
    int subj3;
    int subj4;
    int subj5;
    int subj6;
    int lab1;
    int lab2;
    MarksNode next;

    MarksNode(String studId,int sem,int subj1,int subj2,int subj3,int subj4,int subj5,int subj6,int lab1,int lab2) {
        this.studId = studId ;
        this.sem = sem;
        this.subj1 = subj1;
        this.subj2 = subj2;
        this.subj3 = subj3;
        this.subj4 = subj4;
        this.subj5 = subj5;
        this.subj6 = subj6;
        this.lab1 = lab1;
        this.lab2 = lab2;
        next = null;
    }
    

}