package util;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InputUtil {

   public  static Scanner scan = new Scanner(System.in);

    public static String getString(){
        while(true){
            System.out.print("Enter : ");
            String input = scan.nextLine();
            if(input.isEmpty())
                System.out.println("Input cannot be empty. try again!. ");
            else
                return input;
        }
    }

    public static int getInt(int from , int to){
        int n=0;
            while (true) {

                System.out.print("Enter : ");
                try {
                    n = scan.nextInt();
                    scan.nextLine();
                    if (!(n >= from && to >= n)) {
                        System.out.println("Invalid Input try again!!!");
                        System.out.println("Enter input from " + from + " to " + to);
                    }
                    break;

                } catch (InputMismatchException e) {
                    System.out.println("Unexcepted Input ");
                    getInt(from, to);
                }
            }
        return n;
    }

    public static char getChar(char from , char to){
        while (true){

                System.out.print("Enter : ");
                char option = scan.nextLine().charAt(0);
                option = Character.toLowerCase(option);

                if(option >= from && to >= option){
                    return option;
                }else {
                    System.out.println("Invalid Input try again!.");
                    System.out.println("Enter input from " + from + " to " + to);
                }
        }
    }

}
