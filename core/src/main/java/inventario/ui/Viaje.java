package inventario.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import inventario.ViajeManager;


public class Viaje extends Group{

	private final String nombre_viaje;
	private final int costo_viaje;
	private final float tiempo_viaje;
	private Skin skin = new Skin(Gdx.files.internal("ui/myskin.json"),new TextureAtlas(Gdx.files.internal("ui/botonskin.atlas")));
	private Label etiqueta_informacion = new Label("",skin);
	private Texture fondo;
	private float ancho = 250f;
	private float alto = 80f;
	private String id_viaje;

	public Viaje(String nombre_viaje,String id_viaje, int costo_viaje, float tiempo_viaje, Texture fondo) {
		this.id_viaje = id_viaje;
		this.costo_viaje = costo_viaje;
		this.tiempo_viaje = tiempo_viaje;
		this.nombre_viaje = nombre_viaje;
		this.fondo = fondo;
		
		setSize(ancho,alto);
		agregarEtiquetaInformacion();
		addListener(new InputListener() {
			public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {

				if(ViajeManager.getViajeSeleccionado() == null) {
					ViajeManager.setViajeSeleccionado(thisViaje());
					return true;
				}
				
				if(ViajeManager.getViajeSeleccionado() != null) {
					if(ViajeManager.getViajeSeleccionado() == thisViaje()) {
						ViajeManager.setViajeSeleccionado(null);
					}else {
						ViajeManager.setViajeSeleccionado(thisViaje());
					}
				}
				return true;
				
		    }
		});
	}
	
	private void agregarEtiquetaInformacion() {
		etiqueta_informacion.setSize(ancho, alto);

		this.addActor(etiqueta_informacion);
	}
	
	public String getNombre_viaje() {
		return nombre_viaje;
	}

	public int getCosto_viaje() {
		return costo_viaje;
	}

	public String getId_viaje() {
		return id_viaje;
	}

	public float getTiempoViaje() {
		return tiempo_viaje;
	}

	@Override
	public void draw(Batch batch, float parentAlpha) {
		
		
		if(ViajeManager.getViajeSeleccionado() == thisViaje()) {
			//System.out.println("seleccionado: " + nombre_viaje);
			//batch.draw(fondoSeleccionado,getX(),getY(),ancho,alto);
			batch.setColor(Color.WHITE);
		}else {
			batch.setColor(0.4f, 0.4f, 0.4f, 1f);
		}
		batch.draw(fondo,getX(),getY(),ancho,alto);
		
		super.draw(batch, parentAlpha);
	}
	private Viaje thisViaje() {
		return this;
	}
}
