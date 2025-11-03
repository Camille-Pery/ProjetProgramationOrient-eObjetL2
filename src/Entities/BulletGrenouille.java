package Entities;

public class BulletGrenouille extends Bullet{
private int reduction;
	public BulletGrenouille(int i, int x, int y, int j, int k, String string, boolean b,int reduction) {
		super(i,x,y,j,k,string,b);
		this.reduction=4*(reduction+1);
	}

	@Override
	public void deplacement() {
		x+=deplacementX;
		y+=deplacementY;
		if(Damage>=1+reduction) {
		this.Damage-=reduction;
		}
		
	}
}
