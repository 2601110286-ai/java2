
package ai1013;

import ai0929.gui.CenterFrame;

import javax.swing.*;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JLabelJButtonImageTest extends JFrame {

    ImageIcon originalIcon = new ImageIcon("imgs/dog2.jpg");
    Image img = originalIcon.getImage();
    Image scaledImg = img.getScaledInstance(300, -1, Image.SCALE_SMOOTH);
    ImageIcon lblIcon = new ImageIcon(scaledImg);

    JLabel lbl = new JLabel();
    boolean flag = true;

    public JLabelJButtonImageTest() {
        setTitle("ImageIcon설정 컴포넌트");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        ImageIcon originalBtnIcon = new ImageIcon("imgs/dog1.png");
        Image btnImg = originalBtnIcon.getImage();
        Image scaledBtnImg = btnImg.getScaledInstance(100, -1, Image.SCALE_SMOOTH);
        ImageIcon btnIcon = new ImageIcon(scaledBtnImg);

        JButton btn = new JButton("Click Here!", btnIcon);
        btn.addActionListener(btnListener);

        lbl.setHorizontalAlignment(JLabel.CENTER);

        add("North", btn);
        add("Center", lbl);

        int w = 500, h = 500;
        int[] locations = CenterFrame.getLocation(w, h);
        setBounds(locations[0], locations[1], w, h);
        setVisible(true);
    }

    ActionListener btnListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (flag) {
                lbl.setIcon(lblIcon);
                flag = false;
            } else {
                lbl.setIcon(null);
                flag = true;
            }
        }
    };

    public static void main(String[] args) {
        new JLabelJButtonImageTest();
    }
}
