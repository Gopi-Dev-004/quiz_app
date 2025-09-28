package util;

import java.util.Scanner;

public class InputUtil {

    static Scanner scan = new Scanner(System.in);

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
