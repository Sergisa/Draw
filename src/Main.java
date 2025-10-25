import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Main {
    static PopupMenu popup;

    public static void main(String[] args) {
        SystemTray systemTray = SystemTray.getSystemTray();

        Image image = Toolkit.getDefaultToolkit().getImage("C:\\Users\\phebr\\IdeaProjects\\Draw\\src\\sticky-note.png");
        popup = new PopupMenu();

        MenuItem showItem = new MenuItem("Show Application");
        showItem.addActionListener(e -> {
            // Code to show or restore the application window
        });
        popup.add(showItem);

        MenuItem exitItem = new MenuItem("Exit");
        exitItem.addActionListener(e -> {
            System.exit(0); // Exit the application
        });
        popup.add(exitItem);

        TrayIcon trayIcon = new TrayIcon(image, "The Tip Text", popup);
        try {
            systemTray.add(trayIcon);
        } catch (AWTException ex) {
//            Logger.getLogger(mainframe.class.getName()).log(Level.SEVERE, null, ex);
        }
        MouseAdapter trayIconMouseAdapter = new MouseAdapter() {
            //  @Override
            public void mouseClicked(MouseEvent e) {
                trayIconMouseClicked(e);
            }
        };


        trayIcon.addMouseListener(trayIconMouseAdapter);

        JPanel mainPanel = new JPanel();
        mainPanel.setOpaque(true);
        mainPanel.setBackground(new Color(0, 0, 0, 0));
        FlowLayout layout = new FlowLayout(FlowLayout.LEFT);
        mainPanel.setLayout(layout);
        mainPanel.getInsets().set(10, 10, 10, 10);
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

    private static void trayIconMouseClicked(MouseEvent evt) {
        if (SwingUtilities.isRightMouseButton(evt)) {
            popup.show(evt.getComponent(), evt.getX(), evt.getY());
        }
    }

}