package ai1013;

import ai0929.gui.CenterFrame;

import javax.swing.*;
import java.awt.*;

public class TextFieldAreaPasswordTest extends JFrame {
    public TextFieldAreaPasswordTest() {
        setTitle("문자열 입력 컴포넌트");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        //한줄입력
        JTextField textField = new JTextField("", 20);
        //여러줄입력
        JTextArea textArea = new JTextArea("", 5, 20);
        //비밀번호입력
        JPasswordField passwordField = new JPasswordField(20);

        add(textField);
        add(textArea);
        add(passwordField);

        int w = 250, h = 250;
        int[] locations = CenterFrame.getLocation(w, h);
        setBounds(locations[0], locations[1], w, h);
        setVisible(true);
    }

    public static void main(String[] args) {
        new TextFieldAreaPasswordTest();
    }
}