import java.util.ArrayList;
import java.util.Scanner;

class Student {

int id;  
String name;  

Student(int id, String name) {  
    this.id = id;  
    this.name = name;  
}

}

public class StudentManagementSystem {

public static void main(String[] args) {  

    ArrayList<Student> list = new ArrayList<>();  
    Scanner sc = new Scanner(System.in);  

    int choice;  

    do {  

        System.out.println("\n1.Add Student");  
        System.out.println("2.View Students");  
        System.out.println("3.Search Student");  
        System.out.println("4.Delete Student");  
        System.out.println("5.Exit");  

        System.out.print("Enter Choice: ");  
        choice = sc.nextInt();  

        switch(choice) {  

            case 1:  

                System.out.print("Enter ID: ");  
                int id = sc.nextInt();  

                sc.nextLine();  

                System.out.print("Enter Name: ");  
                String name = sc.nextLine();  

                list.add(new Student(id, name));  

                System.out.println("Student Added!");  
                break;  

            case 2:  

                for(Student s : list) {  
                    System.out.println(s.id + " " + s.name);  
                }  

                break;  

            case 3:  

                System.out.print("Enter ID to Search: ");  
                int searchId = sc.nextInt();  

                boolean found = false;  

                for(Student s : list) {  

                    if(s.id == searchId) {  

                        System.out.println("Student Found:");  
                        System.out.println(s.id + " " + s.name);  

                        found = true;  
                    }  
                }  

                if(!found) {  
                    System.out.println("Student Not Found!");  
                }  

                break;  

            case 4:  

                System.out.print("Enter ID to Delete: ");  
                int deleteId = sc.nextInt();  

                for(Student s : list) {  

                    if(s.id == deleteId) {  

                        list.remove(s);  

                        System.out.println("Student Deleted!");  
                        break;  
                    }  
                }  

                break;  

            case 5:  

                System.out.println("Program Ended");  
                break;  

            default:  
                System.out.println("Invalid Choice");  
        }  

    } while(choice != 5);  
}

}