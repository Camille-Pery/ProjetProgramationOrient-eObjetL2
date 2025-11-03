package List;

import Entities.Bullet;
import Entities.Ennemie;

public class ListBullet {
Bullet bullet;
ListBullet suivant;
ListBullet precedent;

public ListBullet () {
	this.bullet=null;
	this.suivant=null;
	this.precedent=null;
}
public ListBullet(Bullet b,ListBullet precedent) {
	this.precedent=precedent;
	this.bullet=b;
	this.suivant=null;
}

public void add(Bullet b) {
	ListBullet courant=this;
	while(courant.suivant!=null) {
		courant=courant.suivant;
	}
	courant.suivant=new ListBullet(b,courant);
}
public ListBullet getSuivant() {
	return suivant;
}
public Bullet getBullet() {
	return bullet;
}
public void remove() {
	this.precedent.suivant=this.suivant;
	if(this.suivant!=null) {
		this.suivant.precedent=this.precedent;
	}
}
}
