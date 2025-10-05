package ui;

import service.QuizService;
import service.ScoreService;
import service.UserService;
import util.InputUtil;

import static util.InputUtil.getInt;

public class UserDashboard {

QuizService quizService = new QuizService();
ScoreService scoreService = new ScoreService();
UserService userService = new UserService();

    public  void startUser(){
        boolean run = true;
        while(run){
            System.out.println("""
                  1. Login
                  2. Create new account
                  3. Back menu
                  """);
            int option = InputUtil.getInt(1,3);
            switch (option){
                case 1:
                   userService.userLongIn();
                    break;
                case 2:
                    userService.createNewAccount();
                    break;
                case 3:
                    run = false;
                    break;
            }
        }
    }
}
