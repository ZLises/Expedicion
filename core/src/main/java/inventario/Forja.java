package inventario;

import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import aventureros.Aventurero;
import inventario.ui.SlotUI;
import itemHandling.ItemInstance;
import main.Expedicion.Assets;


public class Forja extends Group{
    private int padding = 14;
    private SlotUI slot1 = new SlotUI(new Slot("Inventario"));
    private SlotUI slot2 = new SlotUI(new Slot("Inventario"));
	private Skin skin = new Skin(Gdx.files.internal("ui/myskin.json"),new TextureAtlas(Gdx.files.internal("ui/botonskin.atlas")));
	
    private TextButton boton = new TextButton("FORJAR",skin);
    private Label etiqueta = new Label("",skin);
    private Random random = new Random();
    private Texture fondo = Assets.manager_asset.get("interfaz/fondo_inventario.png",Texture.class);
    private int valor_mejora_oro = 0;
    private Sound forja_sonido;
    public Forja() {
    	setTouchable(Touchable.enabled);
    	forja_sonido = Assets.manager_asset.get("sounds/forja.wav",Sound.class);
    	construir_forja();
    }
    
    private void construir_forja() {
    	slot1.setPosSlotUI(120 + padding, 50);
    	slot2.setPosSlotUI((120 + 32 + padding + 20), 50);
    	
    	slot1.getSlot().setFondo_slot(Assets.manager_asset.get("interfaz/forja.png",Texture.class));
    	slot2.getSlot().setFondo_slot(Assets.manager_asset.get("interfaz/forja.png",Texture.class));
	
    	addActor(slot1);
    	addActor(slot2);
    	
    	boton.setPosition(0,45);
    	boton.setSize(120, 40);
    	
    	boton.addListener(new ClickListener() {
    		public void clicked(InputEvent e, float x, float y) {
    			obtener_mejora();
    		}
    	});
    	
    	etiqueta.setText("VALOR FORJA: ");
    	etiqueta.setPosition(5,0);
    	etiqueta.setSize(60, 20);
    	addActor(boton);
    	addActor(etiqueta);
    }
    
    private void calculo_mejora_oro() {
    	if(slot1.getSlot().isEmpty() && slot2.getSlot().isEmpty()) {
    		valor_mejora_oro = 0;
    		return;
    	}
    	if(!slot1.getSlot().isEmpty() && !slot2.getSlot().isEmpty()) {
    		valor_mejora_oro = slot1.getSlot().getItem().getValor() + slot2.getSlot().getItem().getValor();
    	}
    	if(!slot1.getSlot().isEmpty() && slot2.getSlot().isEmpty()) {
    		valor_mejora_oro = slot1.getSlot().getItem().getValor();
    	}
    	if(!slot2.getSlot().isEmpty() && slot1.getSlot().isEmpty()) {
			valor_mejora_oro = slot2.getSlot().getItem().getValor();
		}
    }
    public int getValor_mejora_oro() {
		return valor_mejora_oro;
	}

	public void setValor_mejora_oro(int valor_mejora_oro) {
		this.valor_mejora_oro = valor_mejora_oro;
	}

	private void obtener_mejora() {
    	if(slot1.getSlot().isEmpty() || slot2.getSlot().isEmpty()) {
    		return;
    	}
    	if(!slot1.getSlot().getItem().getDefinicion().nombre.equals( slot2.getSlot().getItem().getDefinicion().nombre )) {
    		return;
    	}

    	if(Aventurero.getAventurero().getOro() < valor_mejora_oro) {
    		return;
    	}
    	
    	Aventurero.getAventurero().setOro(Aventurero.getAventurero().getOro() - valor_mejora_oro);
    	
    	ItemInstance item1 = slot2.getSlot().getItem();
    	ItemInstance item2 = slot1.getSlot().getItem();

    	float aumento = 0.5f + random.nextFloat()*(0.5f);
    	
    	item1.setCantidad_mejoras( item1.getCantidad_mejoras() + item2.getCantidad_mejoras() );
    	item1.setPoder( (int)(( (item1.getPoder() + item2.getPoder()) ) * aumento ));
    	item1.setSuerte( (int)( (item1.getSuerte() + item2.getSuerte()) * aumento ));
    	item1.setValor( (int)(( (item1.getValor() + item2.getValor()) ) * aumento ));
    	
    	
    	slot1.getSlot().setItem(null);
    	slot2.getSlot().setItem(item1);
    	forja_sonido.play();
    }
  
	public void updateForja() {
		calculo_mejora_oro();
		etiqueta.setText("Valor forjado: " + valor_mejora_oro);
	}

	public void draw(Batch batch, float alphaParent) {
		 batch.setColor(Color.WHITE);
		 batch.draw(fondo,getX()-4,getY()-4,280+7,100+7);
		   
		 super.draw(batch, alphaParent);
	}
}
