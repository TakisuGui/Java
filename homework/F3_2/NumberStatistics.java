package F3_2;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

/** 实验2题目2：监听文本变化，实时计算一组数字的总和与平均值。 */
public class NumberStatistics {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(NumberStatistics::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("数据总和与平均值计算");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(8, 8));

        JLabel instruction = new JLabel("请输入数字，使用空格、换行或 Tab 分隔：");
        JTextArea inputArea = new JTextArea(10, 36);
        inputArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(inputArea);
        JLabel sumLabel = new JLabel("总和：0");
        JLabel averageLabel = new JLabel("平均值：0");
        JLabel statusLabel = new JLabel("等待输入");

        JPanel resultPanel = new JPanel(new GridLayout(3, 1, 4, 4));
        resultPanel.add(sumLabel);
        resultPanel.add(averageLabel);
        resultPanel.add(statusLabel);

        inputArea.getDocument().addDocumentListener(new DocumentListener() {
            private void refresh() {
                String text = inputArea.getText().trim();
                if (text.isEmpty()) {
                    sumLabel.setText("总和：0");
                    averageLabel.setText("平均值：0");
                    statusLabel.setText("等待输入");
                    return;
                }
                String[] values = text.split("\\s+");
                double sum = 0;
                try {
                    for (String value : values) {
                        double number = Double.parseDouble(value);
                        if (!Double.isFinite(number)) {
                            throw new NumberFormatException("非有限数值");
                        }
                        sum += number;
                    }
                    double average = sum / values.length;
                    sumLabel.setText("总和：" + format(sum));
                    averageLabel.setText("平均值：" + format(average));
                    statusLabel.setText("已统计 " + values.length + " 个数字");
                } catch (NumberFormatException ex) {
                    sumLabel.setText("总和：—");
                    averageLabel.setText("平均值：—");
                    statusLabel.setText("输入包含非法数字，请检查后继续");
                }
            }

            @Override public void insertUpdate(DocumentEvent event) { refresh(); }
            @Override public void removeUpdate(DocumentEvent event) { refresh(); }
            @Override public void changedUpdate(DocumentEvent event) { refresh(); }
        });

        frame.add(instruction, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(resultPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static String format(double value) {
        if (value == Math.rint(value)) {
            return String.format("%.0f", value);
        }
        return String.format("%.4f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
    }
}