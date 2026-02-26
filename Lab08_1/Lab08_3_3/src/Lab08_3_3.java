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
    public void readData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("This program to compute grade. ");
        System.out.print("Enter student id: ");
        id = sc.nextInt();
        System.out.print("Enter fistname: ");
        firstname = sc.next();
        System.out.print("Enter lastname: ");
        lastname = sc.next();
        System.out.print("Enter midterm(30): ");
        mid = sc.nextInt();
        System.out.print("Enter final(30): ");
        fin = sc.nextInt();
        System.out.print("Enter homework(40): ");
        hw = sc.nextInt();
    }
    public void findTotal() {
        total = mid + fin + hw;
    }
    public void computeGrade() {
        if (total >= 80)
            grade = 'A';
        else if (total >= 70)
            grade = 'B';
        else if (total >= 60)
            grade = 'C';
        else if (total >= 50)
            grade = 'D';
        else
            grade = 'F';
    }
    public void showReport(){
        System.out.println("--------------Grade Report-------------- ");
        System.out.println("ID: " + id);
        System.out.println("Name: " + firstname + " " + lastname);
        System.out.println("Midterm: " + mid);
        System.out.println("Final: " + fin);
        System.out.println("Homework: " + hw);
        System.out.println("------------------------------------------ ");
        System.out.println("Total: " + total);
        System.out.println("Grade: " + grade);
        System.out.println("------------------------------------------ ");
    }
}
public class Lab08_3_3 {
    public static void main(String[] args) {
        Student s[];

        s = new Student[10];

        for (int i = 0; i < 10; i++) {
            s[i] = new Student();
            s[i].readData();
            s[i].findTotal();
            s[i].computeGrade();
        }
        for (int i = 0; i < 10; i++)
            s[i].showReport();
    }
}
