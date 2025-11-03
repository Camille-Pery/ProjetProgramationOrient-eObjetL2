package Vision;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JPanel;

public class PanneauMenu extends JPanel implements Runnable{
	private BufferedImage fondMenu;
	private Thread gameThread;

	
	
	public PanneauMenu(View vue) {
		 try {
			fondMenu= ImageIO.read(getClass().getResourceAsStream("/fond/fondDuMenu.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		 setLayout(null);
		 JButton nouveauJeu = new JButton("Nouveau Jeu");
         nouveauJeu.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 vue.afficherChoixMenu();
             }
         });
         
        
        this.add(nouveauJeu);
        nouveauJeu.setBounds( 295,319, 370, 130);
	}

	
	
	public void StartGameThread() {
		gameThread=new Thread(this);
		gameThread.start();
	}
	
	@Override
	public void run() {
		repaint();
	}
	
	
	@Override
	protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dessine l'image en arrière-plan
        if (fondMenu != null) {
            g.drawImage(fondMenu, 0, 0, getWidth(), getHeight(), this);
        }
    }

}
