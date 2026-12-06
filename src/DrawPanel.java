import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class DrawPanel extends JPanel implements CarListener {
    private CarModel model;

    private BufferedImage volvoImage;
    private BufferedImage saabImage;

    public DrawPanel(int x, int y, CarModel model) {
        this.model = model;
        model.addListener(this);

        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);

        try {
            volvoImage = ImageIO.read(
                DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg")
            );

            saabImage = ImageIO.read(
                DrawPanel.class.getResourceAsStream("pics/Saab95.jpg")
            );
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    @Override
    public void onModelChanged() {
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Car car : model.getCars()) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            if (car instanceof Volvo240) {
                g.drawImage(volvoImage, x, y, null);
            } else if (car instanceof Saab95) {
                g.drawImage(saabImage, x, y, null);
            }
        }
    }
}
