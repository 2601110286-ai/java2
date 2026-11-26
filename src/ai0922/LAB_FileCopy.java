package ai0922;

import java.io.*;

public class LAB_FileCopy {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("mydata1.txt"));
            FileWriter fw = new FileWriter("newFile.txt");
            String line = "";

            while (true) {
                line = br.readLine();
                if(line == null) {
                    break;
                }

                fw.write(line + "\n");
            }

            System.out.println("myData1.txt 파일이 newFile.txt 파일로 복사 완료");
            br.close();
            fw.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
