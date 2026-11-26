package ai1006;

import ai0929.gui.CenterFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class RadioButtonTest extends JFrame {
    ImageIcon[] imageIcons;
    JLabel lbl;
    int i;
    JRadioButton[] radios;

    RadioButtonTest() {
        setTitle("라디오버튼 테스트");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panNorth = new JPanel();

        String[] entertainers = {"아이브", "리센느", "에스파"};

        radios = new JRadioButton[entertainers.length];
        imageIcons = new ImageIcon[entertainers.length];

        lbl = new JLabel();

        // 사진을 JLabel 가운데에 배치
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        lbl.setVerticalAlignment(SwingConstants.CENTER);

        ButtonGroup group = new ButtonGroup();

        i = 0;

        for (String entertainer : entertainers) {
            imageIcons[i] = new ImageIcon("imgs/img" + i + ".jpg");

            radios[i] = new JRadioButton(entertainer);

            group.add(radios[i]);

            radios[i].addItemListener(radioListener);

            panNorth.add(radios[i]);

            i++;
        }

        // 처음 실행하면 첫 번째 라디오 버튼 선택
        radios[0].setSelected(true);

        // 첫 번째 이미지 표시
        lbl.setIcon(imageIcons[0]);

        add("North", panNorth);
        add("Center", lbl);

        int w = 1000;
        int h = 800;

        int[] location = CenterFrame.getLocation(w, h);

        setBounds(location[0], location[1], w, h);
        setVisible(true);
    }

    ItemListener radioListener = new ItemListener() {
        @Override
        public void itemStateChanged(ItemEvent e) {

            if (e.getStateChange() == ItemEvent.SELECTED) {

                JRadioButton selectRadio =
                        (JRadioButton) e.getSource();

                if (selectRadio == radios[0])
                    lbl.setIcon(imageIcons[0]);

                else if (selectRadio == radios[1])
                    lbl.setIcon(imageIcons[1]);

                else if (selectRadio == radios[2])
                    lbl.setIcon(imageIcons[2]);
            }
        }
    };

    public static void main(String[] args) {
        new RadioButtonTest();
    }
}