package utilidades;

import com.badlogic.gdx.Gdx;

public class MiTimer {

	private float tiempo_inicial = 0f;
	
	public MiTimer() {}
	
	public void iniciarTimer(float tiempo) {
		tiempo_inicial = tiempo;
	}
	public void updateTimer() {
		if(tiempo_inicial <= 0f) {
			tiempo_inicial = 0f;
		}else {
			tiempo_inicial -= Gdx.graphics.getDeltaTime();
		}
	}
	public float getTiempo() {
		return tiempo_inicial;
	}
}
