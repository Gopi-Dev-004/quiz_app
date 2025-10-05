package service;

import static util.InputUtil.getInt;

public class UserService {
    public  void userLongIn(){

    }
    public  void createNewAccount(){}
    public  void userMenu(){
        boolean run = true;
        while (run){
            System.out.println("""
                    1. Start quiz
                    2. Score details
                    3. Account details cheng
                    4. Back menu
                   
                    """);
            int  option = getInt(1,6);
            switch (option) {
                case 1:
                    //start quiz
                    break;
                case 2:
                    //score
                    break;
                case 3:
                    //change details
                    break;
                case 4:
                    run = false;
                    break;
            }

        }
    }
}
