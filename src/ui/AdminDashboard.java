package ui;

import service.QuestionService;

import static util.InputUtil.getInt;
import static util.InputUtil.scan;

public class AdminDashboard {

    QuestionService questionService = new QuestionService();

    public static int option;
    private final static String ADMIN_PASSWORD = "admin";

    public  void adminLogIn(){
        while (true){
        System.out.print("Enter your password : ");
        String password = scan.nextLine();
        if(ADMIN_PASSWORD.equals(password)){
            adminMenu();
            break;
         }
            System.out.println("Your Password is incorrect!!! Try Again... ");
        }
    }

    public  void adminMenu(){
        boolean run = true;
        while(run) {
            System.out.print("""
                    
                    1. Create new quiz file.
                    2. Alter existing file.
                    3. Demo quiz
                    4. View questions
                    5. View scores
                    6. Ext
                    
                    Choose your option : 
                    """);
            option = getInt(1,6);
            switch (option){
                case 1:
                    questionService.createNewQuizFile();
                    break;
                case 2:
                    questionService.alterExistFile();
                    break;
                case 3:
                    //demo quiz
                    break;
                case 4:
                    //view questions
                    break;
                case 5:
                    //view scores
                    break;
                case 6:
                    run = false;
                    break;

            }
        }
    }


}
