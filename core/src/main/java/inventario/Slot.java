package inventario;

import com.badlogic.gdx.graphics.Texture;

import itemHandling.ItemInstance;
import main.Expedicion.Assets;

public class Slot {
	protected ItemInstance item;
	private String tipo_slot;
	private Texture fondo_slot;
	private float width,height;
	
	public Slot(String tipo_slot) {
		this.tipo_slot = tipo_slot;
		iniciar_textura(tipo_slot);
	}
	
	private void iniciar_textura(String tipo) {
		
		switch(tipo) {
			case "CASCO":
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/casco.png",Texture.class); break;
			case "PECHERA": 
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/pechera.png",Texture.class);break;
			case "ARMA":
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/arma.png",Texture.class); break;
			case "ANILLO":
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/anillo.png",Texture.class); break;
			case "BOTAS":
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/botas.png",Texture.class); break;
			case "CADENA":
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/cadena.png",Texture.class); break;
			case "GUANTES": 
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/guantes.png",Texture.class);break;
			case "ARMA SECUNDARIA":
				iniciar_tamanio();
				fondo_slot = Assets.manager_asset.get("interfaz/arma secundaria.png",Texture.class);break;
			default:
				width = 32;
				height = 32;
				fondo_slot = Assets.manager_asset.get("interfaz/celda.png",Texture.class);
		}
	}
	private void iniciar_tamanio() {
		width = 64;
		height = 64;
	}

	public void setFondo_slot(Texture fondo_slot) {
		this.fondo_slot = fondo_slot;
	}
	
	public float getWidth() {
		return width;
	}

	public void setWidth(float width) {
		this.width = width;
	}

	public float getHeight() {
		return height;
	}

	public void setHeight(float height) {
		this.height = height;
	}

	public Texture getFondo_slot() {
		return fondo_slot;
	}

	public String getTipo_slot() {
		return tipo_slot;
	}

	public boolean isEmpty() {
		return item == null;
	}

	public ItemInstance getItem() {
		return item;
	}

	public void setItem(ItemInstance item) {
		if(item == null) {
			this.item = null;
		}
		this.item = item;
	}
	
}
