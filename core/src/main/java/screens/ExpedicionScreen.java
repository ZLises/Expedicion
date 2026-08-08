package screens;

import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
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
import inventario.InventoryManager;
import inventario.ViajeManager;
import inventario.ui.InventoryUI;
import inventario.ui.Viaje;
import itemHandling.ItemDataBase;
import itemHandling.ItemInstance;
import main.Expedicion.Assets;
import main.Expedicion.Principal;
import utilidades.GameState;
import utilidades.MiTimer;

public class ExpedicionScreen implements Screen{
	
	private SpriteBatch batch;
	private Stage uiStage;
	
	private Skin skin = new Skin(Gdx.files.internal("ui/myskin.json"),new TextureAtlas(Gdx.files.internal("ui/botonskin.atlas")));
	private TextButton boton_volver = new TextButton("Volver",skin);
	private TextButton boton_iniciar = new TextButton("Iniciar",skin);
	private TextButton boton_vender = new TextButton("Vender",skin);
	private InventoryUI inventarioUI = new InventoryUI(81,9,9,"INVENTARIO");
	private InventoryUI inventario_expedicion = new InventoryUI(81,9,9,"RECOMPENSAS");
	private InventoryUI inventario_game_screen;
	private Label etiqueta_oro = new Label("",skin);
	private Label etiqueta_total = new Label("",skin);
	private Label etiqueta_detalle_viaje = new Label("",skin);
	private Label etiqueta_detalle_item = new Label("",skin);

	private GameState estado;
	
	private Viaje viaje1 = new Viaje("Bosque","viaje1", 50,2f, Assets.manager_asset.get("avatar/bosque.png", Texture.class));
	private Viaje viaje2 = new Viaje("Cementerio","viaje2", 150, 4f,Assets.manager_asset.get("avatar/cementerio.png", Texture.class));
	private Viaje viaje3 = new Viaje("Pantano","viaje3", 250,5f,Assets.manager_asset.get("avatar/pantano.png", Texture.class));
	private Viaje viaje4 = new Viaje("Infierno","viaje4", 450, 10f,Assets.manager_asset.get("avatar/infierno.png", Texture.class));
	
	private MiTimer mitimer = new MiTimer();
	
	private ShapeRenderer geometria = new ShapeRenderer();
	private Table tabla = new Table();
	
	private Texture fondo;
	
	private String id_viaje;
	
	private TextureAtlas atlas = Assets.manager_asset.get("iconos.atlas",TextureAtlas.class);
	
	private Sound vender;
	
	public ExpedicionScreen(InventoryUI inventario_game_screen) {
		batch = ((Principal) Gdx.app.getApplicationListener()).batch;
		uiStage = new Stage(new ScreenViewport());
		fondo = Assets.manager_asset.get("interfaz/fondo_dungeon.png",Texture.class);

		estado = GameState.SCREEN_EXPEDICION;
		vender = Assets.manager_asset.get("sounds/vender.wav", Sound.class);
		this.inventario_game_screen = inventario_game_screen;

		agregarBoton();
		agregarBotonIniciar();
		agregarBotonVender();
		
		organizarTabla();
	}

	private void agregarBotonVender() {
		boton_vender.addListener(new ClickListener() {
    		public void clicked(InputEvent e, float x, float y) {
    			venderInventario();
    		}
    	});
	}
	private void venderInventario() {
		inventario_expedicion.venderItems();
		inventario_expedicion.removerItems();
		vender.play(0.2f);
	}
	private void organizarTabla() {
		
        Table tabla_oro = new Table();
        Table tablaViajes = new Table();
		
		tabla_oro.add(new Image(atlas.findRegion("oro"))).size(32).padRight(5);
		tabla_oro.add(etiqueta_oro);
		tabla.setOrigin(0f, 0f);
		tabla.setFillParent(true);
		tabla.add(tabla_oro).pad(10).left();
		tabla.row();
		
		tablaViajes.add(viaje1).width(100).height(70).pad(6).padRight(200);
		tablaViajes.row();
		tablaViajes.add(viaje2).width(100).height(70).pad(6).padRight(200);
		tablaViajes.row();
		tablaViajes.add(viaje3).width(100).height(70).pad(6).padRight(200);
		tablaViajes.row();
		tablaViajes.add(viaje4).width(100).height(70).pad(6).padRight(200);
		
		tabla.add(tablaViajes).top().left().colspan(2);
		tabla.add(inventario_expedicion).padTop(20).width(300).height(300).padRight(30).colspan(2);
		//tabla.add();
		tabla.add(inventarioUI).padTop(20).width(300).height(300).colspan(2);
		
		tabla.row();
		tabla.add(boton_iniciar).padTop(2).width(110).height(40).left();
		tabla.add(etiqueta_detalle_viaje).width(120).height(90).left();
		
		tabla.add(boton_vender).padTop(2).width(110).height(40).right().padRight(5);
		tabla.add(etiqueta_total).padTop(2).width(110).height(90).right().padRight(5);
		
		tabla.add(etiqueta_detalle_item).left().width(180).height(90);
		tabla.add(boton_volver).padTop(2).width(120).height(40).right().padLeft(60);
		tabla.setDebug(false);
		uiStage.addActor(tabla);
	}
	
	public InventoryUI getInventarioUI() {
		return inventarioUI;
	}
	
	private void volverGameScreen() {
		if(estado == GameState.EN_EXPEDICION) return;
		inventario_expedicion.removerItems();
		inventario_game_screen.removerItems();
        inventarioUI.copiarInventario(inventario_game_screen);
		inventarioUI.removerItems();
		ScreenManager.getInstancia().goBack();
	}
	
	private void agregarBoton() {
		boton_volver.setPosition(200, 100);
		boton_volver.setSize(180, 100);
		
		boton_volver.addListener(new ClickListener() {
    		public void clicked(InputEvent e, float x, float y) {
    			volverGameScreen();
    		}
    	});
	}
	
	private void agregarBotonIniciar() {
		boton_iniciar.setPosition(10,100);
		boton_iniciar.setSize(180, 100);
		
		boton_iniciar.addListener(new ClickListener() {
			public void clicked(InputEvent e, float x, float y) {
				iniciarTimer();
			}
		});
	}
	
	private void iniciarTimer() {
		if(ViajeManager.getViajeSeleccionado() == null ) return;
		
		if(estado == GameState.SCREEN_EXPEDICION && Aventurero.getAventurero().getOro()>= ViajeManager.getViajeSeleccionado().getCosto_viaje()) {
			
			mitimer.iniciarTimer(ViajeManager.getViajeSeleccionado().getTiempoViaje());
			boton_iniciar.setDisabled(true);
			boton_volver.setDisabled(true);
			inventario_expedicion.venderItems();
			inventario_expedicion.removerItems();
			id_viaje = ViajeManager.getViajeSeleccionado().getId_viaje();
			Aventurero.getAventurero().setOro( Aventurero.getAventurero().getOro() - ViajeManager.getViajeSeleccionado().getCosto_viaje() );
			estado = GameState.EN_EXPEDICION;
			
		}
		
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		Gdx.input.setInputProcessor(uiStage);
	}

	@Override
	public void render(float delta) {
		// TODO Auto-generated method stub
		//primero actualizar luego dibujar
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
			
		update();
		batch.begin();
		batch.draw(fondo, 0, 0, 1048, 500);	
		draw(batch,delta);
		batch.end();
		geometria.begin(ShapeRenderer.ShapeType.Filled);
        geometria.setColor(0.2f, 0.8f, 0.2f, 1);
        geometria.rect(10, 10, 100 * mitimer.getTiempo(), 20);
        geometria.end();
				
		uiStage.act(delta);
		uiStage.draw();
	}
	
	private void draw(SpriteBatch batch, float delta) {
		// TODO Auto-generated method stub
		// Progreso
		
	}
	private void update() {
		// TODO Auto-generated method stub
		//System.out.println("VALOR: " + inventario_expedicion.getValorInventario());
		mitimer.updateTimer();
		etiqueta_oro.setText(":" + Aventurero.getAventurero().getOro());
		etiqueta_total.setText("TOTAL: \n" + " "+ inventario_expedicion.getValorInventario());
		if(estado == GameState.EN_EXPEDICION && mitimer.getTiempo() == 0f) {
			estado = GameState.EXPEDICION_TERMINADA;
		}
		
		if(estado == GameState.EXPEDICION_TERMINADA) {
			estado = GameState.SCREEN_EXPEDICION;
			boton_iniciar.setDisabled(false);
			boton_volver.setDisabled(false);
			generarRecompensa(Aventurero.getAventurero().getPoder(),Aventurero.getAventurero().getSuerte());
		}
		
		if(ViajeManager.getViajeSeleccionado() != null) {
			etiqueta_detalle_viaje.setText(ViajeManager.getViajeSeleccionado().getNombre_viaje()+"\n" +
									      "\nCosto:" + ViajeManager.getViajeSeleccionado().getCosto_viaje()+" ORO" +
									      "\nTiempo:" +String.format("%.0f",  ViajeManager.getViajeSeleccionado().getTiempoViaje())+ " seg");		
		}else {
			etiqueta_detalle_viaje.setText("");
		}
		
		if(InventoryManager.getItemSeleccionado()!=null) {
			etiqueta_detalle_item.setText(InventoryManager.getItemSeleccionado().getDefinicion().nombre + 
										   "\nPODER: " + InventoryManager.getItemSeleccionado().getPoder() + 
										   "\nSUERTE: " + InventoryManager.getItemSeleccionado().getSuerte() + 
										   "\nVALOR: " + InventoryManager.getItemSeleccionado().getValor() + 
										   "\nMEJORA: +" + InventoryManager.getItemSeleccionado().getCantidad_mejoras()+
										   "\nRAREZA: " + InventoryManager.getItemSeleccionado().getRareza());
		}
	}
	
	private void generarRecompensa(int poder, int suerte) {
		int cantidad = 1;
		Random random = new Random();
		cantidad += poder / 100;

		float extraChance = (poder % 100) / 100f;
		if (random.nextFloat() < extraChance) {
			cantidad++;
		}
		for(int i=0;i<cantidad;i++) {
			ItemInstance item = ItemDataBase.getInstance().rollLoot(suerte,id_viaje);
			inventario_expedicion.agregarItemEnPosicion(item, i);
		}
	}
	@Override
	public void resize(int width, int height) {
		// TODO Auto-generated method stub
		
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
