import java.util.Scanner;

public class Project{
   
    public static void main(String[] args) {
        
        Scanner scan = new Scanner (System.in);
        students stud = new students();
        System.out.println("add or check");
            
        System.out.println("Input student details:");
        System.out.println("Name:");
        stud.setname(scan.nextLine());
        System.out.println("Age:");
        stud.setage(scan.nextInt());
        System.out.println("Year");
        stud.setyear(scan.nextLine());
        stud.setyear(scan.nextLine());
           
        System.out.println("Added: " + stud.getname() + ", " + stud.getage() + ", " + stud.getyear());
        scan.close();
    }
}