package List;

import Entities.Ennemie;

public class ListEnnemies {
Ennemie ennemie;
ListEnnemies suivant ;
ListEnnemies precedent ;

public ListEnnemies() {
this.suivant=null;
this.precedent=null;
this.ennemie=null;
}

public ListEnnemies(Ennemie e,ListEnnemies l) {
	this.suivant=null;
	this.precedent=l;
	this.ennemie=e;
}

public void add(Ennemie ennemie) {
	ListEnnemies courant=this;
	while(courant.suivant!=null) {
		courant=courant.suivant;
	}
	courant.suivant=new ListEnnemies(ennemie,courant);
}

public ListEnnemies getSuivant() {
	return suivant;
}
public Ennemie getEnnemie() {
	return ennemie;
}
public void remove() {
	this.precedent.suivant=this.suivant;
	if(this.suivant!=null) {
	this.suivant.precedent=this.precedent;
}}
}
