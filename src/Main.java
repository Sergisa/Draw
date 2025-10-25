import javax.swing.*;
import java.awt.*;


public class Main {
    public static void main(String[] args) {
        JPanel mainPanel = new JPanel();
        mainPanel.setOpaque(true);
        mainPanel.setBackground(new Color(0,0,0,0));
        FlowLayout layout = new FlowLayout(FlowLayout.LEFT);
        mainPanel.setLayout(layout);
        mainPanel.getInsets().set(10,10,10,10);
        mainPanel.setVisible(true);
        mainPanel.doLayout();

        JButton mainButton = new JButton("Click me");
        mainPanel.add(mainButton);

        Window mainWindow = new Window(null);
        mainWindow.setAlwaysOnTop(true);
        mainWindow.setVisible(true);
        mainWindow.setBackground(new Color(140, 140, 140, 179));
        mainWindow.pack();
        mainWindow.doLayout();
        mainWindow.setSize(mainPanel.getPreferredSize());
        mainWindow.add(mainPanel);
    }
}