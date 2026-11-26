package ai0825;

import org.w3c.dom.ls.LSOutput;

import javax.swing.*;
import java.util.Random;

public class RandomArray {
    public static void main(String[] args) {
        String[] wiseSay = {"ddd", "ddddddddd", "dddddddddddddddd"};
        Random random = new Random();
        int randomIndex = random.nextInt(wiseSay.length);
        System.out.println("오늘의 명언:" + wiseSay[randomIndex]);
    }
}
