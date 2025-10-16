package utils;

import java.io.*;

public class FileManager {
    public static void saveBattle(String log, String filename) {
        try {
            FileWriter writer = new FileWriter(filename);
            writer.write(log);
            writer.close();
            System.out.println("Бій збережено у " + filename);
        } catch (Exception e) {
            System.out.println("Помилка при збереженні!");
        }
    }

    public static void replayBattle(String filename) {
        try {
            FileReader reader = new FileReader(filename);
            BufferedReader bufferedReader = new BufferedReader(reader);
            String line;
            System.out.println("Відтворення бою з " + filename + ":");
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            bufferedReader.close();
        } catch (Exception e) {
            System.out.println("Помилка при читанні!");
        }
    }
}