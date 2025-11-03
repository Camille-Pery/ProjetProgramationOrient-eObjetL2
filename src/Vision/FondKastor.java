package Vision;

import java.awt.Graphics;
import java.util.Random;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class FondKastor extends JPanel implements Runnable{
BufferedImage fond;
Thread gameThread;
	
public  FondKastor() {
	Random rd=new Random();
	
	 try {
			fond= ImageIO.read(getClass().getResourceAsStream("/fond/KastorFond.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
}

public void StartGameThread() {
	gameThread=new Thread(this);
	gameThread.start();
}

@Override
	public void run() {
		repaint();
		
	}

protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    // Dessine l'image en arrière-plan
    if (fond != null) {
        g.drawImage(fond, 0, 0, getWidth(), getHeight(), this);
    }
}

}
