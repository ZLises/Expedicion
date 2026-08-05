package screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;

public class ScreenManager {

	private static ScreenManager instancia_actual;
	private Game game;
	private Screen screen_anterior;
	
	public ScreenManager(Game game) {
		this.game = game;
	}
	
	public static void init_screen(Game game) {
		if(instancia_actual == null) {
			instancia_actual = new ScreenManager(game);
		}
	}
	
	public static ScreenManager getInstancia() {
		return instancia_actual;
	}
	
	public void setScreen(Screen screen) {
		if(game.getScreen() != null) {
			screen_anterior = game.getScreen();
			game.getScreen().dispose();
		}
			game.setScreen(screen);
	}
		
	public void goBack() {
		if(screen_anterior != null) {
			game.setScreen(screen_anterior);
		}
	}
	
	
}
