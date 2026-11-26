package ai0922;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LAB_AddLineNumber {
    public static void main(String[] args) {
        try {
            // File을 읽기
            //BufferedReader br = new BufferedReader(new FileReader("D:/FileIOTest/mydata1.txt")); //절대경로
            BufferedReader br = new BufferedReader(new FileReader("mydata1.txt")); //상대경로
            String line = "";
            int count = 1;

            while (true){
                line = br.readLine();
                if (line == null)
                    break;
                System.out.println(count++ + ": " + line);
            }
            br.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
