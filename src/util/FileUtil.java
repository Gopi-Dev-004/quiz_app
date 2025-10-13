package util;

import blueprint.Question;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.jar.JarOutputStream;

public class FileUtil {

    public static boolean createQuizFile(String fileName) {
        try {
            File newFile = new File("resources/QuizFiles"+File.separator + fileName + ".txt");
            if (newFile.exists())
                return false;

            if (newFile.createNewFile())
                return true;

            else {
                System.out.println("File not created!!!");
                return false;
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return false;
    }

    public static void addQuestions(String fileName, ArrayList<Question> questions){
        File file = new File("resources/QuizFiles"+File.separator+fileName+".txt");
        writeObject(file,questions);
    }

    public  static <T> void writeObject(File file, ArrayList<T> obj){
        try(
                FileOutputStream fos = new FileOutputStream(file);
                ObjectOutputStream oos = new ObjectOutputStream(fos)
                ) {
            oos.writeObject(obj);
            oos.flush();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static int showFile(){
        File files = new File("resources/QuizFiles");
        String[] fileName = files.list();
        if(fileName == null) return 0;

        int order = 1;
        for(String f : fileName){
            System.out.println(order+". "+f.substring(0,f.length()-4));
            order++;
        }
        return order;
    }

}
