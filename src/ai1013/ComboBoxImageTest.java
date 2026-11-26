package ai1013;

import ai0929.gui.CenterFrame;

import javax.swing.*;
import java.awt.*;

public class ComboBoxImageTest extends JFrame {

    public ComboBoxImageTest() {
        setTitle("문자열 입력 컴포넌트");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        String[] items = {"강아지", "고양이", "토끼", "미어캣", "코알라"};

        JComboBox<String> comboBox = new JComboBox<>(items);
        add("North", comboBox);

        JLabel lbl = new JLabel();
        lbl.setHorizontalAlignment(JLabel.CENTER);
        add("Center", lbl);

        comboBox.addActionListener(e -> {
            int index = comboBox.getSelectedIndex();

            String[] images = {
                    "imgs/dog3.jpg",
                    "imgs/cat1.jpg",
                    "imgs/rabbit1.jpg",
                    "imgs/mirecat1.jpg",
                    "imgs/coala1.jpg"
            };

            ImageIcon icon = new ImageIcon(images[index]);
            Image img = icon.getImage().getScaledInstance(
                    180, 180, Image.SCALE_SMOOTH
            );

            lbl.setIcon(new ImageIcon(img));
        });

        comboBox.setSelectedIndex(0);

        int w = 350, h = 350;
        int[] locations = CenterFrame.getLocation(w, h);
        setBounds(locations[0], locations[1], w, h);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ComboBoxImageTest();
    }
}