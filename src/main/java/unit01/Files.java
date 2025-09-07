package main.java.unit01;
import java.io.File; // Import the File class
import static main.java.unit01.FileWriterapp.fileReading; 


public class Files {
    public static void main(String[] args){
        File file = new File("a_file.txt");
        String path = file.getAbsolutePath();
        String name = file.getName();
        boolean exists = file.exists();
        float length = file.length();

        if (exists ==  true){
            System.out.println("\nDoes " + name + " exists: " + exists);
            System.out.println("Absolute path: " + path);
            System.out.println("File name: " + name);
            System.out.println("File length: " + length + " bytes\n");
        }
        else{
            System.out.println("\n Does " + name + " exists: " + exists + "\n");
        }

        fileReading(name);
    }
}
