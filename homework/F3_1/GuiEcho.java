package F3_1;

import javax.swing.*;
import java.awt.*;


public class GuiEcho {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(GuiEcho::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("我的第一个 GUI 窗口");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        JLabel resultLabel = new JLabel("输入内容将在这里显示");
        JTextField inputField = new JTextField(20);
        JButton showButton = new JButton("显示文本");
        showButton.addActionListener(event -> resultLabel.setText(inputField.getText()));

        frame.add(new JLabel("请输入文本："));
        frame.add(inputField);
        frame.add(showButton);
        frame.add(resultLabel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
