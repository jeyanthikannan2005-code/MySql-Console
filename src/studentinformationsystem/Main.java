package studentinformationsystem;

import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        while (true) 
        {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Insert Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();
            switch (choice) 
            {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email : ");
                    String email = sc.nextLine();
                    System.out.print("Enter Course : ");
                    String course = sc.nextLine();
                    System.out.print("Enter Fee : ");
                    double fee = sc.nextDouble();
                    Student s =new Student( name,email,course,fee);
                    service.addStudent(s);
                    break;
                case 2:
                    service.displayStudents();
                    break;
                case 3:
                    System.out.print("Enter ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Course : ");
                    String newCourse = sc.nextLine();
                    System.out.print("Enter New Fee : ");
                    double newFee = sc.nextDouble();
                    service.updateStudent(id,newCourse,newFee);
                    break;
                case 4:
                    System.out.print("Enter ID : ");
                    int deleteId = sc.nextInt();
                    service.deleteStudent(deleteId);
                    break;
                case 5:
                    sc.nextLine();
                    System.out.print("Enter Email : ");
                    String searchEmail = sc.nextLine();
                    service.searchStudent(searchEmail);
                    break;
                case 6:
                    System.out.println("Thank You");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}