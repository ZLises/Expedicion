package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import main.Expedicion.Assets;


public class LoadingGameScreen implements Screen{

	private Texture icono_carga = new Texture("interfaz/poder.png");
	private Image img_carga = new Image(icono_carga);
	private Stage uiStage;
	
	public LoadingGameScreen() {
		uiStage = new Stage(new ScreenViewport());
		Gdx.input.setInputProcessor(uiStage);
		img_carga.setPosition(900, 100);
		uiStage.addActor(img_carga);
	}
	
	
	@Override
	public void show() {
		// TODO Auto-generated method stub
		Assets.manager_asset.load("items.atlas",TextureAtlas.class);
		Assets.manager_asset.load("iconos.atlas",TextureAtlas.class);
		Assets.manager_asset.load("interfaz/slotfondo.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("avatar/avatar1.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("avatar/bosque.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("avatar/cementerio.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("avatar/infierno.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("avatar/pantano.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/celda.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/anillo.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/arma.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/arma secundaria.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/botas.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/cadena.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/casco.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/guantes.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/pechera.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/forja.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("fondo_medieval.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/fondoTaberna.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/fondo_taberna.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/fondo_dungeon.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/fondo_inventario.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("interfaz/cartel.png", com.badlogic.gdx.graphics.Texture.class);
		Assets.manager_asset.load("sounds/forja.wav", Sound.class);
		Assets.manager_asset.load("sounds/vender.wav", Sound.class);
	}

	@Override
	public void render(float delta) {
		// TODO Auto-generated method stub
		ScreenUtils.clear(0.1f, 0.1f, 0.1f, 1);

        // update() devuelve true cuando terminó de cargar
        if (Assets.manager_asset.update()) {
            ScreenManager.getInstancia().setScreen(new GameScreen());
            return;
      
        }
        img_carga.rotateBy(360*delta);
        uiStage.act();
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
