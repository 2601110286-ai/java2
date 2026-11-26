package ai0922;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LAB_SpyMessageDecode {
    public static void main(String[] args) {
        try {
            Scanner s = new Scanner(new File("secret.txt"));

            while (s.hasNextLine()) {
                String line = s.nextLine();
                String decode = "";

                for (int i = 0; i < line.length(); i++) {
                    int num = (int) line.charAt(i);
                    num -= 100;
                    decode += (char) num;
                }

                System.out.println(decode);
            }

            s.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}