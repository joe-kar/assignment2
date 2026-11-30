import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.ArrayList;

public class ImageLoader {
    // Just a single image, Done: Generalize
    BufferedImage volvoImage;
    BufferedImage saabImage;

    public ImageLoader() {
        // Print an error message in case file is not found with a try/catch block
        try {
            // You can remove the "pics" part if running outside of IntelliJ and
            // everything is in the same folder.
            // volvoImage = ImageIO.read(new File("Volvo240.jpg"));
            this.volvoImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg"));
            this.saabImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Saab95.jpg"));
        } catch (IOException ex)
        {
            ex.printStackTrace();
        }
    }

    public BufferedImage bufferImage(String carName) {
        if (carName.equals("Volvo240")) {
            return this.volvoImage;
        } else if (carName.equals("Saab95")) {
            return this.saabImage;
        } else {
            throw new IllegalArgumentException("Unknown car type");
        }
    }
}