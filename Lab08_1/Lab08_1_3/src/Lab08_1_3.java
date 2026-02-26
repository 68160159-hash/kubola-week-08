import java.util.Scanner;
class Student {
    int id;
    String firstname;
    String lastname;
    int mid;
    int fin;
    int hw;
    int total;
    char grade;
}

public class Lab08_1_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 ;
        stu = new Student();
        System.out.println("This program to compute grade.");
        System.out.print("Enter student id: ");
        s1.id = sc.nextInt();
        System.out.print("Enter firstname: ");
        s1.firstname = sc.next();
        System.out.print("Enter lastname: ");
        s1. lastname = sc.next();
        System.out.print("Enter midterm[30]: ");
        s1.mid = sc.nextInt();
        System.out.print("Enter final[30]: ");
        s1.fin = sc.nextInt();
        System.out.print("Enter homework[40]: ");
        s1.hw = sc.nextInt();

        s1.total = s1.mid + s1.fin + s1.hw;

        if (s1.total >= 80)
            s1.grade = 'A';
        else if (s1.total >= 70)
            s1.grade = 'B';
        else if (s1.total >= 60)
            s1.grade = 'C';
        else if (s1.total >= 50)
            s1.grade = 'D';
        else s1.grade = 'F';

        System.out.println("----------------Grade Report----------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + firstname + " " + lastname);
        System.out.println("Midterm: " + mid);
        System.out.println("Final: " + fin);
        System.out.println("Homework: " + hw);
        System.out.println("--------------------------------------------");
        System.out.println("Total: " + total);
        System.out.println("Grade: " + grade);
        System.out.println("Total Score : " + stu.total);
        System.out.println("Grade : " + stu.grade);
    }
}
