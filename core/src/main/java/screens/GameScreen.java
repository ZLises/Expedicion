package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import aventureros.Aventurero;
import inventario.Forja;
import inventario.InventoryManager;
import inventario.ui.EquipamientoUI;
import inventario.ui.InventoryUI;
import itemHandling.ItemDataBase;
import itemHandling.ItemInstance;
import main.Expedicion.Assets;
import main.Expedicion.Principal;

public class GameScreen implements Screen{

	private SpriteBatch batch;
	private Stage uiStage;
	private Texture fondo;
	
	private InventoryUI inventario = new InventoryUI(81,9,9,"INVENTARIO");
	private EquipamientoUI equipo = new EquipamientoUI();

	private Forja forja = new Forja();

	private Skin miskin = new Skin(Gdx.files.internal("ui/myskin.json"),new TextureAtlas(Gdx.files.internal("ui/botonskin.atlas")));
	
	private Label etiqueta_detalles = new Label("", miskin);
	private Label etiqueta_detalles_item = new Label("", miskin);
	private Label etiqueta_oro = new Label("", miskin);

	private TextButton boton_expedicion = new TextButton("EXPEDICION",miskin);
	private TextButton boton_salir = new TextButton("Salir",miskin);
	
	private ExpedicionScreen expedicion_screen = new ExpedicionScreen(inventario);
	
	private Table tabla = new Table();
	
	private TextureAtlas atlas = Assets.manager_asset.get("iconos.atlas",TextureAtlas.class);
	private Texture avatar;
	
	public GameScreen() {
		batch = ((Principal) Gdx.app.getApplicationListener()).batch;
		uiStage = new Stage(new ScreenViewport());
		fondo = Assets.manager_asset.get("interfaz/fondoTaberna.png",Texture.class);
		avatar = Assets.manager_asset.get("avatar/avatar1.png",Texture.class);

		agregarInventarios(600,100);
		agregarBoton();
		agregarBotonSalir();
		organizarTabla();
		
		Aventurero.getAventurero().setOro(1200);
	}

	private void organizarTabla() {
		Table tabla_oro = new Table();
		Table tabla_avatar = new Table();
		
		tabla.setFillParent(true);
		tabla.setOrigin(0f,0f);
		
		tabla_oro.add(new Image(atlas.findRegion("oro"))).size(32).padRight(5);
		tabla_oro.add(etiqueta_oro).padRight(35);
		tabla_oro.add(boton_salir).width(80).height(25);
		
		tabla.add(tabla_oro).padLeft(30).left().padTop(5).height(40);
		tabla.row();
		tabla.add(equipo).pad(5).width(300).height(200).padLeft(30).padTop(20);
		
		tabla_avatar.add(new Image(avatar)).width(180).height(180).padBottom(10);
		tabla_avatar.row();
		tabla_avatar.add(boton_expedicion).width(180).height(60).bottom().center();
		tabla_avatar.setDebug(false);
		tabla.add(tabla_avatar).padLeft(10).padRight(50).bottom();
		
		
		tabla.add(inventario).pad(5).width(300).height(300).padLeft(38);
		tabla.row();
		tabla.add(etiqueta_detalles).width(180).height(120).padLeft(30).left().padBottom(20);
		tabla.add(etiqueta_detalles_item).width(130).height(120).padLeft(5).left().padBottom(20);
		tabla.add(forja).width(230).height(100).pad(18).padBottom(20).padTop(10);
		
		tabla.setDebug(false);
		
		uiStage.addActor(tabla);
	}

	
	private void agregarBoton() {
		boton_expedicion.addListener(new ClickListener() {
    		public void clicked(InputEvent e, float x, float y) {
    			irExpedicionScreen();
    		}
    	});
	}
	private void agregarBotonSalir() {
		boton_salir.addListener(new ClickListener() {
			public void clicked(InputEvent e, float x, float y) {
				Gdx.app.exit();
			}
		});
	}
	private void irExpedicionScreen() {
		inventario.copiarInventario(expedicion_screen.getInventarioUI());
		ScreenManager.getInstancia().setScreen(expedicion_screen);
	}
	
	private void agregarInventarios(float posX, float posY) {

		for(int i=0;i<10;i++) {
			ItemInstance item = ItemDataBase.getInstance().rollLoot(100,"viaje4");
			inventario.agregarItemEnPosicion(item, i);
		}

	}
	
	public void draw(SpriteBatch batch,float delta) {
		batch.draw(fondo, 0, 0, 1048, 500);
	}
	public void update() {
		Aventurero.getAventurero().setPoder(equipo.getPoderEquipamiento());
		Aventurero.getAventurero().setSuerte(equipo.getSuerteEquipamiento());
		
		if(InventoryManager.getItemSeleccionado() != null) {
			etiqueta_detalles_item.setText(InventoryManager.getItemSeleccionado().getDefinicion().nombre + 
										   "\nPODER: " + InventoryManager.getItemSeleccionado().getPoder() + 
										   "\nSUERTE: " + InventoryManager.getItemSeleccionado().getSuerte() + 
										   "\nVALOR: " + InventoryManager.getItemSeleccionado().getValor() + 
										   "\nMEJORA: +" + InventoryManager.getItemSeleccionado().getCantidad_mejoras()+
										   "\nRAREZA: " + InventoryManager.getItemSeleccionado().getRareza());
		}else {
			etiqueta_detalles_item.setText("");
		}
		
		etiqueta_detalles.setText("-AVENTURERO-\n\n" + " Poder : " + Aventurero.getAventurero().getPoder() + "\n" + 
			     " Suerte: " + Aventurero.getAventurero().getSuerte());
		etiqueta_oro.setText(":" + Aventurero.getAventurero().getOro());
		forja.updateForja();
	}
	
	@Override
	public void show() {
		Gdx.input.setInputProcessor(uiStage);
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
        update();
		batch.begin();
			draw(batch,delta);
		batch.end();
		
		uiStage.act(delta);
		uiStage.draw();
	}

	@Override
	public void resize(int width, int height) {
		// TODO Auto-generated method stub
		uiStage.getViewport().update(width, height, true);
	}

	@Override
	public void pause() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void resume() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void hide() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void dispose() {
		// TODO Auto-generated method stub
		
	}

}
