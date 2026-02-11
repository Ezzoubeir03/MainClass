import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
    System.out.println("Hello, Ezzoubeir!");
    Scanner scan = new Scanner(System.in);
    System.out.println("Please enter you name : ");
    String name = scan.nextLine();
    System.out.println("Welcome" + " " + name + " " + "to java programming "); 
    scan.close();
    }
} 