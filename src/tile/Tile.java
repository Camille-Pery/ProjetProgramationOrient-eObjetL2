package tile;

import java.awt.image.BufferedImage;

import Entities.Tourelle;

public class Tile {
private BufferedImage image;
private Tourelle tourelle=null;
private boolean estPlacable;

public boolean possedeTourelle() {
	if(tourelle!=null) {
		return true;
	}return false;
}

public boolean addTourelle(Tourelle t) {
	
	if(this.tourelle==null) {
		this.tourelle=t;
		return true;
	}
	
	return false;
}

public void removeTourelle() {
	this.tourelle=null;
}

public boolean damage(int degat) {
	if(tourelle.degatSubi(degat)) { 
		this.tourelle=null; //la tourelle n'as plus de pv elle est morte
		return true;
	}return false;
}

public void heal(int healTotale) {
	if(this.tourelle!=null) {
		System.out.println("pb");
		tourelle.heal(healTotale);
	}
}

public Tourelle getTourelle() {
	return tourelle;
}
public boolean estPlacable() {
	return estPlacable;
}
public void setPlacable(boolean b) {
	this.estPlacable=b;
}
public void setImage(BufferedImage image) {
	this.image=image;
}
public BufferedImage getImage() {
	return image;
}

}
