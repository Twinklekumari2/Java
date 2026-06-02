package codehelp;

import java.util.Scanner;

public class lec{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("My age is: " + age);

        byte marks = 100;
        System.out.println("My marks: " + marks);

        short noOfBooks = 5000;
        System.out.println("No of books: " + noOfBooks);

        // int age = 21000;
        // System.out.println("My Age: " + age);

        long pen = 5443000L;
        System.out.println("No of pens: " + pen);

        float pi = 3.14f;
        System.out.println("Value of pi: " + pi);

        double deci = 3.499992922;
        System.out.println("value of decimal: " + deci);

        boolean found = true;
        System.out.println("Boolean value: " + found);

        char ch = 'k';
        System.out.println("Character: " + (char)(ch+2));

        int myNum = 500;
        byte myNum2 = (byte)myNum;
        System.out.println("Byte: " + myNum2);





    }
}