package object;

import java.io.IOException;
import javax.imageio.ImageIO;

import main.GamePanel;

public class OBJ_Door extends SuperObject {

    public OBJ_Door(GamePanel gp) {

        name = "Door";
        collision = true;

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/res/objects/door.png"));
            image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
