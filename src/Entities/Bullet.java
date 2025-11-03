package Entities;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Bullet {
public int Damage,deplacementX,deplacementY;
public boolean estMagic;
public BufferedImage image;
public int x,y;
static int tileSize; //static car la même pour tous les bullets.

public Bullet(int Damage,int x,int y,int depX,int depY,String nameImage,boolean Magic) {
	this.Damage=Damage;
	this.x=x*tileSize;
    this.y=y;
    this.deplacementX=depX;
    this.deplacementY=depY;
    this.estMagic=Magic;
    try {
		image= ImageIO.read(getClass().getResourceAsStream(nameImage));
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
public Bullet() {
};

public static void initialiseTileSize(int x) {
	tileSize=x;
}

public void deplacement() {
	x+=deplacementX;
	y+=deplacementY;
}
public boolean colision(int Ennemiex) {
	//a modifierS
	if(this.x+5>Ennemiex && this.x-5<Ennemiex) {
		return true;
	}
	return false;
}
}
