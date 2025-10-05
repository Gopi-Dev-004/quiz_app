package ui;

import util.InputUtil;

public class MainMenu {
    AdminDashboard adminDashboard = new AdminDashboard();
    UserDashboard userDashboard = new UserDashboard();

    public void start(){

        boolean run = true;

        while(run){
            show();
            int choice = InputUtil.getInt(1,3);
            switch (choice)
            {
                case 1:
                    userDashboard.startUser();
                break;

                case 2:
                    adminDashboard.adminLogIn();
                break;

                case 3:
                    System.out.println("Thank you...");
                    run = false;
            }

        }
    }
    private void show(){
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("""
                
                1. User Dashboard.
                2. Admin Dashboard.
                3. Exit!.
                  """);
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------");
    }
}
