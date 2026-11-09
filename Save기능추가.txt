package ai1103;

import center.SetFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.*;

public class MenuTest extends JFrame {

    JTextArea textArea = new JTextArea();
    JFileChooser fileChooser = new JFileChooser();
    JFrame frame;

    String[] iconFileNames = {
            "new", "open", "save", "close",
            "white", "blue", "magenta"
    };

    Color[] colorNames = {
            Color.WHITE, Color.BLUE, Color.MAGENTA
    };

    JButton[] btns = new JButton[7];

    public MenuTest() {
        frame = this;

        // 스크롤 패널
        JScrollPane scrollPane = new JScrollPane(
                textArea,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        textArea.setLineWrap(false);
        add(scrollPane, BorderLayout.CENTER);

        // =========================
        // JToolBar
        // =========================

        JToolBar toolBar = new JToolBar();
        add(toolBar, BorderLayout.NORTH);

        for (int i = 0; i < btns.length; i++) {

            btns[i] = new JButton(createIcon(i));

            btns[i].setPreferredSize(new Dimension(45, 40));
            btns[i].setToolTipText(iconFileNames[i]);
            btns[i].addActionListener(btnListener);

            toolBar.add(btns[i]);
        }

        // =========================
        // JMenuBar
        // =========================

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");

        menuBar.add(fileMenu);
        menuBar.add(editMenu);

        // File 메뉴
        JMenuItem newMenuItem = new JMenuItem("New");
        JMenuItem openMenuItem = new JMenuItem("Open");
        JMenuItem saveMenuItem = new JMenuItem("Save");
        JMenuItem closeMenuItem = new JMenuItem("Close");

        fileMenu.add(newMenuItem);
        fileMenu.add(openMenuItem);
        fileMenu.add(saveMenuItem);
        fileMenu.add(closeMenuItem);

        newMenuItem.addActionListener(fileListener);
        openMenuItem.addActionListener(fileListener);
        saveMenuItem.addActionListener(fileListener);
        closeMenuItem.addActionListener(fileListener);

        // Edit 메뉴
        JMenuItem whiteMenuItem = new JMenuItem("White");
        JMenuItem blueMenuItem = new JMenuItem("Blue");
        JMenuItem magentaMenuItem = new JMenuItem("Magenta");

        editMenu.add(whiteMenuItem);
        editMenu.add(blueMenuItem);
        editMenu.add(magentaMenuItem);

        whiteMenuItem.addActionListener(backgroundListener);
        blueMenuItem.addActionListener(backgroundListener);
        magentaMenuItem.addActionListener(backgroundListener);

        SetFrame.setFrame(this, "메뉴만들기", 500, 500);
    }

    // =========================
    // 아이콘 생성 메서드
    // =========================

    public ImageIcon createIcon(int index) {

        BufferedImage image = new BufferedImage(
                32, 32, BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D g = image.createGraphics();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        if (index == 0) {
            // New : 문서 아이콘
            g.setColor(Color.WHITE);
            g.fillRect(7, 4, 18, 24);

            g.setColor(Color.DARK_GRAY);
            g.drawRect(7, 4, 18, 24);

            g.drawLine(11, 11, 21, 11);
            g.drawLine(11, 16, 21, 16);
            g.drawLine(11, 21, 18, 21);

        } else if (index == 1) {
            // Open : 폴더 아이콘
            g.setColor(new Color(255, 193, 7));
            g.fillRoundRect(3, 10, 26, 18, 4, 4);
            g.fillRect(5, 6, 12, 8);

            g.setColor(Color.DARK_GRAY);
            g.drawRoundRect(3, 10, 26, 18, 4, 4);

        } else if (index == 2) {
            // Save : 디스켓 아이콘
            g.setColor(new Color(60, 130, 220));
            g.fillRoundRect(5, 4, 22, 24, 3, 3);

            g.setColor(Color.WHITE);
            g.fillRect(10, 5, 12, 8);
            g.fillRect(10, 18, 12, 9);

            g.setColor(Color.DARK_GRAY);
            g.drawRect(10, 18, 12, 9);
            g.drawLine(13, 21, 19, 21);
            g.drawLine(13, 24, 19, 24);

        } else if (index == 3) {
            // Close : 빨간 X 아이콘
            g.setColor(Color.RED);
            g.setStroke(new BasicStroke(5));

            g.drawLine(8, 8, 24, 24);
            g.drawLine(24, 8, 8, 24);

        } else {
            // White, Blue, Magenta
            g.setColor(colorNames[index - 4]);
            g.fillOval(4, 4, 24, 24);

            g.setColor(Color.DARK_GRAY);
            g.setStroke(new BasicStroke(2));
            g.drawOval(4, 4, 24, 24);
        }

        g.dispose();

        return new ImageIcon(image);
    }

    // =========================
    // 파일 읽기 메서드
    // =========================

    public String readFile(File selectedFile) {

        StringBuilder totalLines = new StringBuilder();

        try (
                FileReader fr = new FileReader(selectedFile);
                BufferedReader br = new BufferedReader(fr)
        ) {
            String line;

            while ((line = br.readLine()) != null) {
                totalLines.append(line).append("\n");
            }

        } catch (FileNotFoundException e) {
            return "File not found";

        } catch (IOException e) {
            return "File read error";
        }

        return totalLines.toString();
    }

    // =========================
    // 파일 저장 메서드
    // =========================

    public void saveFile() {

        int result = fileChooser.showSaveDialog(frame);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = fileChooser.getSelectedFile();

            // 기존 파일이 있으면 덮어쓰기 확인
            if (selectedFile.exists()) {

                int answer = JOptionPane.showConfirmDialog(
                        frame,
                        "이미 존재하는 파일입니다. 덮어쓰시겠습니까?",
                        "저장 확인",
                        JOptionPane.YES_NO_OPTION
                );

                if (answer != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            try (
                    FileWriter fw = new FileWriter(selectedFile);
                    BufferedWriter bw = new BufferedWriter(fw)
            ) {
                bw.write(textArea.getText());

                JOptionPane.showMessageDialog(
                        frame,
                        "파일이 저장되었습니다."
                );

            } catch (IOException e) {
                JOptionPane.showMessageDialog(
                        frame,
                        "파일 저장 오류: " + e.getMessage()
                );
            }
        }
    }

    // =========================
    // File 메뉴 이벤트
    // =========================

    ActionListener fileListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            File selectedFile;

            switch (e.getActionCommand()) {

                case "New":
                    textArea.setText("");
                    break;

                case "Open":
                    int result = fileChooser.showOpenDialog(frame);

                    if (result == JFileChooser.APPROVE_OPTION) {
                        selectedFile = fileChooser.getSelectedFile();
                        textArea.setText(readFile(selectedFile));
                        textArea.setCaretPosition(0);
                    }
                    break;

                case "Save":
                    saveFile();
                    break;

                case "Close":
                    System.exit(0);
                    break;
            }
        }
    };

    // =========================
    // Edit 메뉴 이벤트
    // =========================

    ActionListener backgroundListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            Color color = null;

            switch (e.getActionCommand()) {

                case "White":
                    color = Color.WHITE;
                    break;

                case "Blue":
                    color = Color.BLUE;
                    break;

                case "Magenta":
                    color = Color.MAGENTA;
                    break;
            }

            textArea.setBackground(color);
        }
    };

    // =========================
    // 툴바 버튼 이벤트
    // =========================

    ActionListener btnListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            JButton eBtn = (JButton) e.getSource();
            File selectedFile;

            if (eBtn == btns[0]) {
                // New
                textArea.setText("");

            } else if (eBtn == btns[1]) {
                // Open
                int result = fileChooser.showOpenDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {
                    selectedFile = fileChooser.getSelectedFile();
                    textArea.setText(readFile(selectedFile));
                    textArea.setCaretPosition(0);
                }

            } else if (eBtn == btns[2]) {
                // Save
                saveFile();

            } else if (eBtn == btns[3]) {
                // Close
                System.exit(0);

            } else {
                // 배경색 변경
                for (int i = 0; i < colorNames.length; i++) {

                    if (eBtn == btns[i + 4]) {
                        textArea.setBackground(colorNames[i]);
                        break;
                    }
                }
            }
        }
    };

    public static void main(String[] args) {
        new MenuTest();
    }
}