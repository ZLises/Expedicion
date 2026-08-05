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

import aventureros.Aventurero;
import inventario.Inventory;
import inventario.Slot;
import itemHandling.ItemInstance;
import main.Expedicion.Assets;

public class InventoryUI extends Group{

	private int columnas,filas, width, height;

	private int padding = 1;
	private int slotSize = 32;
	private Inventory inventario;
	private Texture fondo;
	private Skin miskin = new Skin(Gdx.files.internal("ui/myskin.json"),new TextureAtlas(Gdx.files.internal("ui/botonskin.atlas")));
	private Label etiqueta;
	
	public InventoryUI(int cant_items,int columnas, int filas,String nombre_inventario) {
		this.columnas = columnas;
		this.filas = filas;
		etiqueta = new Label(nombre_inventario,miskin);
		//getX()+32*2,getY()+height+5,32*5,32
		
		inventario = new Inventory(cant_items);
		fondo = Assets.manager_asset.get("interfaz/fondo_inventario.png",Texture.class);
		
		construir();
		etiqueta.setSize(120,30);
		etiqueta.setPosition(getX() + 32*2 + 6, getY() + height + 5);
		//etiqueta.setText("asdasdas");
		this.addActor(etiqueta);
		setTouchable(Touchable.enabled);
	}
	
	private void construir() {
		clearChildren();
		
		SlotUI slot;
        for (int i=inventario.getListaSlot().size() - 1;i>-1;i--) {
        	
        	slot = new SlotUI(inventario.getSlotInventario(i));
            
            int col = i % columnas;
            int row = i / columnas;

            float x = col * (slotSize + padding);
			int totalRows = (int) Math.ceil(
			        (float) inventario.getListaSlot().size() / columnas
			);
			
			float y = (totalRows - 1 - row) * (slotSize + padding);

			slot.setPosSlotUI(x, y);

            addActor(slot);
            
        }
		setSize(
		    columnas * (slotSize + padding),
		    filas * (slotSize + padding)
		);
		width = columnas * (slotSize + padding);
		height =  filas * (slotSize + padding);
	}
	
	public void draw(Batch batch, float alphaParent) {
	   batch.setColor(Color.WHITE);
	   batch.draw(fondo,getX()-4,getY()-4,width+7,height+7);
	   batch.draw(fondo,getX()+32*2,getY()+height+5,32*5,32);
	   
	   super.draw(batch, alphaParent);
    }

	public void agregarItem(ItemInstance item) {
		inventario.agregarItem(item);
	}
	
	public int agregarItemEnPosicion(ItemInstance item, int index) {
	  return inventario.agregarItemEnPosicion(item, index);
	}
	
	public void copiarInventario(InventoryUI destino) {
		int i = 0;
		while(i<inventario.getListaSlot().size()) {
			if(!inventario.getListaSlot().get(i).isEmpty()) {
				destino.getInventario().getListaSlot().get(i).setItem(inventario.getListaSlot().get(i).getItem());
			}
			i++;
		}
	}
	public void removerItems() {
	   for(Slot slot: inventario.getListaSlot()) {
		   slot.setItem(null);
	   }
	}
	
	public Inventory getInventario() {
		return inventario;
	}
	
	public int getValorInventario() {
		int acumulador = 0;
		for(Slot slot: inventario.getListaSlot()) {
			if(!slot.isEmpty()) {
				acumulador += slot.getItem().getValor();
			}
		}
		return acumulador;
	}
	public void venderItems() {
		int acumulador = 0;
		for(Slot slot: inventario.getListaSlot()) {
			if(!slot.isEmpty()) {
				acumulador += slot.getItem().getValor();
			}
		}
		Aventurero.getAventurero().setOro(Aventurero.getAventurero().getOro() + acumulador);
	}
}
