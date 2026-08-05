package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class MenuScreen implements Screen{
	
	private Stage uiStage;
	private Skin skin = new Skin(Gdx.files.internal("ui/myskin.json"),new TextureAtlas(Gdx.files.internal("ui/botonskin.atlas")));
	private TextButton boton_jugar = new TextButton("JUGAR",skin);
	private TextButton boton_salir = new TextButton("SALIR",skin);
	private Table tabla = new Table();
	private Texture poder;
	
	public MenuScreen() {
		uiStage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(uiStage);
        poder = new Texture("interfaz/poder.png");
        accion_boton_jugar();
        accion_boton_salir();
        organizarTabla();
        
	}
	private void organizarTabla() {
		
		tabla.setFillParent(true);
		tabla.setOrigin(0f,0f);
		tabla.add(new Image(poder)).width(90).height(90).padBottom(15).row();;
		tabla.add(boton_jugar).width(180).height(80).padBottom(15).row();
		tabla.add(boton_salir).width(180).height(80).padBottom(15);
		
		uiStage.addActor(tabla);
		
	}
	
	private void accion_boton_jugar() {
		boton_jugar.addListener(new ClickListener() {
    		public void clicked(InputEvent e, float x, float y) {
    			 irLoadingScreen();
    		}
		});
	}
	private void accion_boton_salir() {
		boton_salir.addListener(new ClickListener() {
			public void clicked(InputEvent e, float x, float y) {
				Gdx.app.exit();
			}
		});
	}
	
	private void irLoadingScreen() {
		ScreenManager.getInstancia().setScreen(new LoadingGameScreen());
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render(float delta) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		Gdx.gl.glClearColor(0.1f, 0.1f, 0.3f, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
	 /*
		if(Gdx.input.isKeyPressed(Input.Keys.ENTER)) {
			  irLoadingScreen();
		}
	*/
		uiStage.act(delta);
		uiStage.draw();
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
