import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class Main {

    public static void main(String[] args) {

        // Enter data using BufferReader
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));

        // Reading data using readLine
        String nameFile = null;
        try {
            System.out.println("Enter the file name: ");
            nameFile = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("\n\n");
        // 1 - the input is a class
        // 0 - it is a jar/folder
        int isClass = 1;

        //// we get a jar as argument
        if(jarFile(nameFile)){
            isClass = 0;
        }

        // we get a folder as argument
        if(folder(nameFile) && isClass == 1){
            isClass = 0;
        }

        // we got a class file
        if(isClass == 1) {
            LoadClass.detailsClass(nameFile);
        }
    }

    private static boolean jarFile(String nameFile){
        try {
            JarFile jar = new JarFile(new File(nameFile));

            if(jar.getJarEntry(nameFile) != null){

                for(Enumeration<JarEntry> je = jar.entries(); je.hasMoreElements();) {
                    JarEntry j = je.nextElement();
                    if (!j.isDirectory()) {
                        String[] split = j.getName().split("\\.",2);
                        LoadClass.detailsClass(split[0]);
                    }
                    else {
                        String[] split = j.getName().split("\\.",2);
                        folder(split[0]);
                    }
                }
                return true;
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    private static boolean folder(String nameFile){
        //File folder = new File("C:\\Users\\Io\\Desktop\\scoala\\Prog. avansata\\Laboratorul 12 - Compulsory\\src\\main\\java");
        File folder = new File(nameFile);
        File[] listOfFiles = folder.listFiles();
        if (folder.isDirectory()) {
            for (File file : listOfFiles) {
                if (file.isFile()) {
                    String[] split = file.getName().split("\\.",2);

                    System.out.println("File name : " + split[0] + "-----------------------------------------------");
                    LoadClass.detailsClass(split[0]);
                    System.out.println("\n\n");
                }
                else if(file.isDirectory()){
                    String[] split = file.getName().split("\\.",2);
                    folder(split[0]);
                }
            }
            return true;
        } else {
            return false;
        }
    }
}


