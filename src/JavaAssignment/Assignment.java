package JavaAssignment;

import java.util.Scanner;

public class Assignment {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printNumbersDescending(); //Q1


        printEvenOrOdd(); // Q2


        String result = checkNumberType(0);
        System.out.println(result); // Q3


        int sum = calculateSum(0,0);
        System.out.println("The sum is " + sum); // Q4


        numberAnalyzer(); // Q5 1&2


        checkNumberTypeTwo(0); // Q5 3


        calculateSumTwo(0,0); //  Q5 4
    }



    //Q1 The method prints from 10 - 1
    public static void printNumbersDescending() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }


    //Q2 The method prints from 1- 10 and explains if the printed number is even or odd
    public static void printEvenOrOdd() {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0){
                System.out.println(i + "-> Even");
            } else {
                System.out.println(i + "-> Odd");
            }
        }

    }


    //Q3 The method returns the type of the number based on the input
    public static String checkNumberType(int number){
        System.out.println("Please enter number: ");
        int input = scanner.nextInt();

        if(input>0){
            return ("Positive");
        } else if (input==0) {
            return ("Zero");
        }else {
            return ("Negative");
        }

    }


    //Q4 The method calculates the sum of two int numbers and returns the result
    public static int calculateSum(int number1, int number2){
        int a = 10;
        int b = 20;
        return a + b;
    }


    /*
     Q5 1&2 The method prints from 10 - 1 and explains if the printed number is even or odd in a do while loop
     which has a condition that the keeps the value at or above 1
     */
    public static void numberAnalyzer(){
        int num = 10;
        do {
            if (num % 2 == 0){
                System.out.println(num + " -> Even");
            } else{
                System.out.println(num + " -> Odd");}
            num--;
        } while(num >= 1);
    }


    /*
    Q5 3 - The method checks the inserted number and prints its type in a do while loop and asks to repeat
      until the input is false
    */
    public static int checkNumberTypeTwo(int number){
        int num;
        boolean again = false;

        do {
            System.out.println("Please enter number: ");
            num = scanner.nextInt();
            if (num > 0) {
                System.out.println("Positive");
            } else if (num < 0) {
                System.out.println("Negative");
            } else{
                System.out.println("Zero");
            }
            System.out.println("Do you need to repeat? ");
            again = scanner.nextBoolean();
        }
        while(again);
        return num;
    }

    /*
    Q5 4 - The method calculates the sum of two inserted int numbers in a do while loop and asks to repeat
       until the input is false then prints a thank you statement
        */
    public static void calculateSumTwo(int number1, int number2){
        int num1;
        int num2;
        boolean again = false;

        do {
            System.out.println("Please enter 1st number: ");
            num1 = scanner.nextInt();
            System.out.println("Please enter 2nd number: ");
            num2 = scanner.nextInt();

            int sum2 = num1 + num2;
            System.out.println("The sum of your two numbers is " + sum2);

            System.out.println("Do you need to repeat? ");
            again = scanner.nextBoolean();

            System.out.println("Thank you for using Number Analyzer.");

        } while (again);
    }
}

