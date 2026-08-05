package inventario;

import inventario.ui.Viaje;

public class ViajeManager {
	private static Viaje viaje_seleccionado = null;
	
	public static Viaje getViajeSeleccionado() {
		return viaje_seleccionado;
	}
	public static void setViajeSeleccionado(Viaje viaje) {
		viaje_seleccionado = viaje;
	}
	
}
