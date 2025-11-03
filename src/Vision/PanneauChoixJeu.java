package Vision;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

public class PanneauChoixJeu extends JPanel implements Runnable{
	private BufferedImage fondMenu;
	private Thread gameThread;
	private JButton[] modeDeJeu=new JButton[2];
	private JButton[] choixDifficulte=new JButton[3];
	private JButton[] choixTile=new JButton[3];
	private ImageIcon iconeTile1 = new ImageIcon("res/tiles/arbre-1.png.png");
	private ImageIcon iconeTile2 = new ImageIcon("res/tiles/arbre-2.png.png");
	private ImageIcon iconeTile3 = new ImageIcon("res/tiles/arbre-3.png.png");
	
	
	public PanneauChoixJeu(View vue) {
		 try {
			fondMenu= ImageIO.read(getClass().getResourceAsStream("/fond/choixDeMode.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		 setLayout(null);
		 
		 
		 JButton infini = new JButton("Infini");
         infini.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 vue.setEstInfini(true);
                 reinitialiseColorButton(modeDeJeu,0);
             }
         });
         modeDeJeu[0]=infini;
         
        
        this.add(infini);
        infini.setBounds(163,140, 290, 90);
        
        JButton normal = new JButton("normal");
        normal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vue.setEstInfini(true);
                reinitialiseColorButton(modeDeJeu,1);
            }
        });
        
        modeDeJeu[1]=normal;
       this.add(normal);
       normal.setBounds( 510,140, 290, 90);
       
       
       JButton facile = new JButton("facile");
       facile.setBackground(Color.blue);
       facile.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               vue.setDifficulté(1);
               reinitialiseColorButton(choixDifficulte,0);
           }
       });
       
       choixDifficulte[0]=facile;
      this.add( facile);
      facile.setBounds(335,283, 290, 61);
      
      JButton moyen = new JButton("moyen");
      moyen.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
              vue.setDifficulté(2);
              reinitialiseColorButton(choixDifficulte,1);
          }
      });
      
      choixDifficulte[1]=moyen;
     this.add(moyen);
     moyen.setBounds(335,350, 290, 61);
     
     
     JButton difficile = new JButton("difficile");
     difficile.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
             vue.setDifficulté(3);
             reinitialiseColorButton(choixDifficulte,2);
         }
     });
     
     choixDifficulte[2]=difficile;
    this.add( difficile);
    difficile.setBounds(335,418, 290, 61);
       
       
       
       
    JButton Tile1 = new JButton(iconeTile1);
    Tile1.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        	 vue.setNumTile(0);
            lockTile(0);
        }
    });
    
    choixTile[0]=Tile1;
   this.add(Tile1);
   Tile1.setBounds(640,283, 61, 61);
   
   JButton Tile2 = new JButton(iconeTile2);
   Tile2.addActionListener(new ActionListener() {
       @Override
       public void actionPerformed(ActionEvent e) {
    	   vue.setNumTile(1);
           lockTile(1);
       }
   });
   
   choixTile[1]=Tile2;
  this.add(Tile2);
  Tile2.setBounds(640,350, 61, 61);
  
  
  JButton Tile3 = new JButton(iconeTile3);
  Tile3.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
          vue.setNumTile(2);
          lockTile(2);
      }
  });
  
  choixTile[2]=Tile3;
 this.add(Tile3);
 Tile3.setBounds(640,418, 61, 61);
       
       
       
       
       
       JButton lanceJeu = new JButton("Lancer le jeu");
       lanceJeu.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               vue.afficherJeu();
           }
       });
       
      
      this.add(lanceJeu);
      lanceJeu.setBounds( 335,510, 290, 90);
      lockTile(0);
      reinitialiseColorButton(modeDeJeu,1);
      reinitialiseColorButton(choixDifficulte,1);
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
	
	public static void reinitialiseColorButton(JButton[] tab,int indexButton) {
		for(int i=0;i<tab.length;i++) {
			tab[i].setBackground(new Color(237, 127, 16));//couleur Orange
		}
		tab[indexButton].setBackground(new Color(244, 102, 27));//couleur Carotte
		
	}
	
	public void lockTile(int numButton) {
		for(int i=0;i<3;i++) {
			choixTile[i].setEnabled(true);
		}
		choixTile[numButton].setEnabled(false);
	}

}

