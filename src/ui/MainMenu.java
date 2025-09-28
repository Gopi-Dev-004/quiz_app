package ui;

import util.InputUtil;

public class MainMenu {

    public void start(){

        boolean run = true;

        while(run){
            show();
            char choice = InputUtil.getChar('a','c');
            switch (choice)
            {
                case 'a':

                break;

                case 'b':

                break;

                case 'c':
                    System.out.println("Thank you...");
                    run = false;
            }

        }
    }
    private void show(){
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("""
                
                A. User Dashboard.
                B. Admin Dashboard.
                C. Exit!.
                  """);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------");
    }
}
