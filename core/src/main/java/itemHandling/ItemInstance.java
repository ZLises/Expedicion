package itemHandling;

import java.util.UUID;

public class ItemInstance {
	private ItemDefinition definicion;
	private final UUID uiid;
	private int cantidad = 1;
	private int cantidad_mejoras = 1;
	private int poder,valor,suerte;
	private final String tipo;
	private final String rareza;
	
	public ItemInstance(ItemDefinition definicion) {
		this.uiid = UUID.randomUUID();
		this.definicion = definicion;
		poder = definicion.poder;
		valor = definicion.valor;
		suerte = definicion.suerte;
		tipo = definicion.tipo;
		rareza = definicion.rareza;
	}
	
	
	public String getRareza() {
		return rareza;
	}


	public String getTipo() {
		return tipo;
	}


	public int getSuerte() {
		return suerte;
	}


	public void setSuerte(int suerte) {
		this.suerte = suerte;
	}


	public int getCantidad_mejoras() {
		return cantidad_mejoras;
	}


	public void setCantidad_mejoras(int cantidad_mejoras) {
		this.cantidad_mejoras = cantidad_mejoras;
	}


	public int getPoder() {
		return poder;
	}


	public void setPoder(int poder) {
		this.poder = poder;
	}


	public int getValor() {
		return valor;
	}


	public void setValor(int valor) {
		this.valor = valor;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public UUID getUiid() {
		return uiid;
	}

	public ItemDefinition getDefinicion() {
		return definicion;
	}

	public void setDefinicion(ItemDefinition definicion) {
		this.definicion = definicion;
	}
	
	
}
