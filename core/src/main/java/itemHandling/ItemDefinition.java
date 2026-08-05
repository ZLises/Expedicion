package itemHandling;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import main.Expedicion.Assets;

public class ItemDefinition {

	public String id;
	public String nombre;
	public String path;
	public boolean stackeable;
	public int stackMax;
	public String tipo;
	public String rareza;
	public int poder; 
	public int suerte; 
	public int valor;
	public int cant_mejoras=1;
	
	public TextureRegion getIconTexture()
	{
		TextureAtlas atlas = Assets.manager_asset.get(path,TextureAtlas.class);

		return atlas.findRegion(id);
	}

}
