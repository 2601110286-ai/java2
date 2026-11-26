package ai0922;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriterTest1 {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("myData2.txt");
            String line = "";
            Scanner s = new Scanner(System.in);

            while (true) {
                System.out.print("저장할 내용을 입력하시오(종료시 exit 입력): ");
                line = s.nextLine();

                if (line.equals("exit")) {
                    break;
                }

                fw.write(line + "\n");
            }

            fw.close();

            System.out.println("myData2.txt에 내용 저장 완료");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}