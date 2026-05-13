package Assignment;

import javax.swing.*;
import java.awt.*;
// here the ImagePanel is in a "IS-A" relation with JPanel
public class ImagePanel extends JPanel {

    private Image backgroundImage;

    public ImagePanel(String imagePath) {

        backgroundImage = new ImageIcon(imagePath).getImage();

        setLayout(new BorderLayout());
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.drawImage(
                backgroundImage,
                0,
                0,
                getWidth(),
                getHeight(),
                this
        );
    }
}