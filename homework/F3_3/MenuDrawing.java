package F3_3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;


public class MenuDrawing{
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MenuDrawing::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("简单绘图程序");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        DrawingPanel drawingPanel = new DrawingPanel();
        JLabel statusLabel = new JLabel("当前图形：无", SwingConstants.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("文件");
        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.addActionListener((ActionEvent event) -> frame.dispose());
        fileMenu.add(exitItem);

        JMenu drawMenu = new JMenu("绘图");
        addShapeItem(drawMenu, "直线", DrawingPanel.LINE, drawingPanel, statusLabel);
        addShapeItem(drawMenu, "矩形", DrawingPanel.RECTANGLE, drawingPanel, statusLabel);
        addShapeItem(drawMenu, "圆形", DrawingPanel.OVAL, drawingPanel, statusLabel);

        menuBar.add(fileMenu);
        menuBar.add(drawMenu);
        frame.setJMenuBar(menuBar);
        frame.add(drawingPanel, BorderLayout.CENTER);
        frame.add(statusLabel, BorderLayout.SOUTH);
        frame.setSize(520, 380);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void addShapeItem(JMenu menu, String title, int shape,
                                     DrawingPanel panel, JLabel statusLabel) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(event -> {
            panel.setShape(shape);
            statusLabel.setText("当前图形：" + title);
        });
        menu.add(item);
    }
    private static class DrawingPanel extends JPanel {
        static final int NONE = 0;
        static final int LINE = 1;
        static final int RECTANGLE = 2;
        static final int OVAL = 3;
        private int shape = NONE;

        DrawingPanel() {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createTitledBorder("绘图区"));
        }

        void setShape(int shape) {
            this.shape = shape;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setColor(new Color(35, 95, 170));
            g.setStroke(new BasicStroke(3));
            int x = getWidth() / 2 - 70;
            int y = getHeight() / 2 - 45;
            switch (shape) {
                case LINE:
                    g.drawLine(x, y + 45, x + 140, y + 45);
                    break;
                case RECTANGLE:
                    g.drawRect(x, y, 140, 90);
                    break;
                case OVAL:
                    g.drawOval(x, y, 140, 90);
                    break;
                default:
                    g.setColor(Color.GRAY);
                    g.drawString("请从“绘图”菜单选择图形", x - 45, y + 45);
            }
            g.dispose();
        }
    }
}
