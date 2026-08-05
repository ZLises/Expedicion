package main.Expedicion;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import screens.MenuScreen;
import screens.ScreenManager;

public class Principal extends Game {
    public SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        
        ScreenManager.init_screen(this);
        
        ScreenManager.getInstancia().setScreen(new MenuScreen());

    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}
