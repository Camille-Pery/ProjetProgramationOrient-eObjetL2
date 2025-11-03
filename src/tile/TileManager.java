package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import Entities.*;
import Vision.GameModele;
import Vision.GamePanel;

public class TileManager {
 
	GameModele gm;
	Tile[] tile;
	Tile[][] mapTileInt;
	private int nombreLigne,nombreColone,TileSize;
	
public TileManager(GameModele gm,int difficulté,int numTile) {
		this.gm=gm;
		nombreLigne=gm.getNombreLigne();
		nombreColone =gm.getNombreColone();
		TileSize=gm.getTileSize();
		tile=new Tile[10];
		mapTileInt=new Tile[nombreLigne][nombreColone];
		getTileImage();
		switch(difficulté) {
		case 1:loadMap("/maps/mapFacile.txt",numTile);
		       break;
		case 2:loadMap("/maps/mapNormal.txt",numTile);
	       break;
		case 3:loadMap("/maps/mapDifficile.txt",numTile);
	       break;
		}
		
		}
	
public void loadMap(String nomCarte,int numTile) {  //permet à partir du bloc note de créer la carte.
		  try {
			  InputStream is =getClass().getResourceAsStream(nomCarte);
			  BufferedReader br=new BufferedReader(new InputStreamReader(is));
			  
			  int col =0;
			  int row =0;  
			  
			  while(col <nombreColone && row <nombreLigne) {
				  
				  String line =br.readLine();
				  
				  while(col < nombreColone) {
					  
					  String numbers[] = line.split(" ");
					  
					  int num =Integer.parseInt(numbers[col]);
					  
					  mapTileInt[row][col]=new Tile();
					  mapTileInt[row][col].setImage(tile[num+numTile*2].getImage());
					  mapTileInt[row][col].setPlacable(tile[num+numTile*2].estPlacable());
					  col++;
				  }
				  if(col == nombreColone) {
					  col =0;
					  row ++;
				  }
				  
			  }
			 
			  
    br.close();
    
}catch(Exception e) {
			  
		  }
	  }

public boolean addTourelle(int x,int y,Tourelle T) {
	if(x<nombreColone && y<nombreLigne) {
		
	
	return mapTileInt[y][x].addTourelle(T);
	}
	return false;
}

public boolean possedeTourelle(int x,int y) {
	return mapTileInt[y][x].possedeTourelle();
}

public boolean degatsSubi(int x,int y,int degats) {
	return mapTileInt[y][x].damage(degats);
}

public Tourelle getTourelle(int x,int y) {
	return mapTileInt[y][x].getTourelle();
}
	
public void removeTourelle(int x,int y) {
	mapTileInt[y][x].removeTourelle();
}

public boolean tourelleTouchable(int x,int y) {
	Tourelle t=mapTileInt[y][x].getTourelle();
	if(t!=null) {
		return t.estTouchable();
	}
	return false;
}

public void healZone(int x,int y,int healTotal) {
	for(int i=x-1;i<x+2;i++) {
		for(int j=y-1;j<y+2;j++) {
			if(estDans(i,j)) {
				mapTileInt[j][i].heal(healTotal);
				
			}
		}
	}
}
	
	
	
public void getTileImage() {
		try {
			
			tile[0]=new Tile();
			tile[0].setImage(ImageIO.read(getClass().getResourceAsStream("/tiles/tiles1.png")));
			tile[0].setPlacable(true);
			
			
			tile[1]=new Tile();
			tile[1].setImage(ImageIO.read(getClass().getResourceAsStream("/tiles/arbre-1.png.png")));
			tile[1].setPlacable(false);
			
			tile[2]=new Tile();
			tile[2].setImage(ImageIO.read(getClass().getResourceAsStream("/tiles/tiles2.png")));
			tile[2].setPlacable(true);
			
			
			tile[3]=new Tile();
			tile[3].setImage(ImageIO.read(getClass().getResourceAsStream("/tiles/arbre-2.png.png")));
			tile[3].setPlacable(false);
			
			tile[4]=new Tile();
			tile[4].setImage(ImageIO.read(getClass().getResourceAsStream("/tiles/tiles3.png")));
			tile[4].setPlacable(true);
			
			
			tile[5]=new Tile();
			tile[5].setImage(ImageIO.read(getClass().getResourceAsStream("/tiles/arbre-3.png.png")));
			tile[5].setPlacable(false);
			
			
			
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

	
	public void draw(Graphics2D g2) {
	int colone =0;
	int ligne=0;
	int x=0;
	int y=0;
	 
	while(colone<nombreColone && ligne<nombreLigne) {
		g2.drawImage(mapTileInt[ligne][colone].getImage(),x,y,TileSize,TileSize,null);
		colone++;
		x+=TileSize;
		if(colone == nombreColone) {
			colone=0;
			x=0;
			ligne++;
			y+=TileSize;
		}
	}
	}
	public boolean estDans(int x,int y) {
		if(x>=0 && y>=0) {
		if(x<mapTileInt.length) {
			if(y<mapTileInt[0].length) {
				return true;
			}
		}}return false;
	}
	
	public boolean estPlacable(int x, int y) {
		return mapTileInt[y][x].estPlacable();
	}
	

}
