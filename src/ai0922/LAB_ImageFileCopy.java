package ai0922;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class LAB_ImageFileCopy {
    public static void main(String[] args) {
        try {
            FileInputStream fin = new FileInputStream("855_1.jpg");
            FileOutputStream fon = new FileOutputStream("100.jpg");

            int data;

            while ((data = fin.read()) != -1) {
                fon.write((byte)data);
            }

            fin.close();
            fon.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}