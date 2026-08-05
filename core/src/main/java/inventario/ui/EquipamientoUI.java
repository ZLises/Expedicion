package inventario.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import inventario.Equipamiento;
import inventario.Inventory;
import inventario.Slot;
import main.Expedicion.Assets;

public class EquipamientoUI extends Group{

	private Equipamiento equipamiento;
	private Texture fondo;
	private Skin miskin = new Skin(Gdx.files.internal("ui/myskin.json"),new TextureAtlas(Gdx.files.internal("ui/botonskin.atlas")));
	private Label etiqueta;
	
	private int[][] posiciones = {
	    {1, 2},
	    {1, 1}, 
	    {2, 1}, 
	    {2, 0}, 
	    {1, 0}, 
	    {0, 0}, 
	    {3, 1}, 
	    {0, 1}  
	};

	public EquipamientoUI() {
		super();
		equipamiento = new Equipamiento();
		construir();
		etiqueta = new Label("EQUIPO",miskin);
		etiqueta.setSize(120,90);
		etiqueta.setPosition(getX()+64-16,getY()+64*3-17);
		this.addActor(etiqueta);
		fondo = Assets.manager_asset.get("interfaz/fondo_inventario.png",Texture.class);
		setTouchable(Touchable.enabled);
	}

	private void construir() {
		clearChildren();

		for (int i = 0; i < posiciones.length; i++) {
			SlotUI slot = new SlotUI(
					equipamiento.getLista_equipamiento().get(i));
	
			slot.setPosSlotUI(
					posiciones[i][0] * slot.getWidth(),
					posiciones[i][1] * slot.getHeight());
	
			addActor(slot);
		}
	}
	
	public int getPoderEquipamiento() {
		int acumulador = 0;
		for(Slot slot : equipamiento.getLista_equipamiento()) {
			if(!slot.isEmpty()) {
				acumulador += slot.getItem().getPoder();
			}
		}
		return acumulador;
	}
	
	public int getSuerteEquipamiento() {
		int acumulador = 0;
		for(Slot slot : equipamiento.getLista_equipamiento()) {
			if(!slot.isEmpty()) {
				acumulador += slot.getItem().getSuerte();
			}
		}
		return acumulador;
	}
	public void draw(Batch batch, float alphaParent) {
		   batch.setColor(Color.WHITE);
		   //batch.draw(fondo,getX()-4,getY()-4,width+7,height+7);
		   batch.draw(fondo,getX()+16,getY()+64*3 + 10,32*5,32);
		   
		   super.draw(batch, alphaParent);
	}
}
