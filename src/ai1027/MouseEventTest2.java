
package ai1027;

import center.SetFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseEventTest2 extends JFrame {
    JLabel lbl = new JLabel();

    MouseListener btnMouseListener = new MouseListener() {
        @Override
        public void mouseClicked(MouseEvent e) {
            System.out.println("버튼에 마우스가 클릭됨");
            lbl.setText("버튼에 마우스가 클릭됨");

            JButton eBtn = (JButton) e.getSource();
            Color color = null;

            switch (eBtn.getText()) {
                case "red":
                    color = Color.RED;
                    break;
                case "blue":
                    color = Color.BLUE;
                    break;
                case "green":
                    color = Color.GREEN;
                    break;
            }

            lbl.setBackground(color);
        }

        @Override
        public void mousePressed(MouseEvent e) {
            System.out.println("버튼에 마우스가 눌림");
            lbl.setText("버튼에 마우스가 눌림");
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            System.out.println("버튼에서 마우스가 떼어짐");
            lbl.setText("버튼에서 마우스가 떼어짐");
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            System.out.println("버튼에 마우스가 들어옴");
            lbl.setText("버튼에 마우스가 들어옴");
        }

        @Override
        public void mouseExited(MouseEvent e) {
            System.out.println("버튼에서 마우스가 나감");
            lbl.setText("버튼에서 마우스가 나감");
        }
    };

    public MouseEventTest2() {
        JPanel panel = new JPanel();
        JButton btnRed = new JButton("red");
        JButton btnBlue = new JButton("blue");
        JButton btnGreen = new JButton("green");

        lbl.setOpaque(true);
        lbl.setHorizontalAlignment(JLabel.CENTER);

        panel.add(btnRed);
        panel.add(btnBlue);
        panel.add(btnGreen);

        add(panel);
        add("South", lbl);

        btnRed.addMouseListener(btnMouseListener);
        btnBlue.addMouseListener(btnMouseListener);
        btnGreen.addMouseListener(btnMouseListener);

        SetFrame.setFrame(this, "MouseEvent Programming", 300, 300);
    }

    public static void main(String[] args) {
        new MouseEventTest2();
    }
}
