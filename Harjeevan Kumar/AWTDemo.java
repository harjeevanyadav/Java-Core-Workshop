import java.awt.*;

public class AWTDemo {
    public static void main(String[] args) {

        // Create Frame
        Frame f = new Frame("AWT Demo");

        // Create Label
        Label l = new Label("Welcome to AWT");

        // Set position and size of label
        l.setBounds(50, 80, 150, 30);

        // Add label to frame
        f.add(l);

        // Frame settings
        f.setSize(300, 200);
        f.setLayout(null);
        f.setVisible(true);
    }
}