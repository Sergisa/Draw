import javax.swing.*;
import java.awt.*;


public class Main {
    public static void main(String[] args) {
        JPanel mainPanel = new JPanel();
        mainPanel.setOpaque(true);
        mainPanel.setBackground(new Color(0,0,0,0));
        mainPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        mainPanel.setSize(500,500);
        mainPanel.setVisible(true);
        mainPanel.doLayout();

        JButton mainButton = new JButton("Click me");
        mainPanel.add(mainButton);

        Window mainWindow = new Window(null);
        //mainWindow.setAlwaysOnTop(true);
        mainWindow.setBounds(mainWindow.getGraphicsConfiguration().getBounds());
        mainWindow.setVisible(true);
        mainWindow.setBackground(new Color(140, 140, 140, 55));
        mainWindow.pack();
        mainWindow.doLayout();
        mainWindow.setSize(500,500);
        mainWindow.add(mainPanel);
    }
}