package service;

import blueprint.Question;
import util.FileUtil;
import util.InputUtil;

import java.util.ArrayList;

public class QuestionService {

    public void createNewQuizFile() {

            System.out.println("Enter file name to create new question file... ");
        while(true){
            String fileName = InputUtil.getString();

            if(fileName.equalsIgnoreCase("exit"))
                return;

            boolean isFileCreated = FileUtil.createQuizFile(fileName);

            if(isFileCreated){
            FileUtil.addQuestions(fileName,addQuestionToFile());
                System.out.println("Quiz created successfully...");
                break;
            }
            else{
                System.out.println("File already exist !!!");
                System.out.println("Try any other names (or) Enter exit ");
            }

        }
    }

    public ArrayList<Question> addQuestionToFile(){

        ArrayList<Question> questions = new ArrayList<>();
        while (true){
            System.out.println("Enter Question without options (or) 'exit' ");
            String question = InputUtil.getString();
            if(question.trim().equalsIgnoreCase("exit"))
                return questions;
            ArrayList<String> option = new ArrayList<>();
            System.out.println("Enter option 'a'");
            option.add(InputUtil.getString());
            System.out.println("Enter option 'b'");
            option.add(InputUtil.getString());

            while (true){
                System.out.println("Enter option "+(char)(option.size()+97)+" (or) exit");
                String nextOption = InputUtil.getString();
                if (nextOption.trim().equalsIgnoreCase("exit"))
                    break;
                option.add(nextOption);
            }

            System.out.println("Enter correct answer 'a' to '"+(char)(option.size()+97)+"' " );
            char answer = InputUtil.getChar('a', (char)(option.size()+97));

            questions.add( new Question(question,option,answer));

        }

    }

    public int showOption(){
        System.out.println("""
                What you want to perform ?
                
                1. Append question
                2. Update question
                3. Delete question
                0. Back menu
                """);

        return InputUtil.getInt(0,3);
    }

    public void alterExistFile(){
        int filePlace = chooseFiles();
        if(filePlace == 0){
            throw new RuntimeException("File not found !!!");
        }
         while(true){

             int choice = showOption();

             if(choice == 0)break;
             else if (choice == 1);
             else if (choice == 2);
             else if(choice == 3);


         }
    }

    public int chooseFiles(){
        System.out.println("\nChoose your file... ");
        int fPlace = FileUtil.showFile();
        if(fPlace == 0)
            return 0;

        return InputUtil.getInt(1,fPlace);
    }
}
