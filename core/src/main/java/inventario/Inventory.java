package inventario;

import java.util.ArrayList;

import itemHandling.ItemInstance;

public class Inventory {
	private ArrayList<Slot> listaSlot = new ArrayList<>();
	private int capacidad,cantidad = 0;
	
	public Inventory(int capacidad) {
		super();
		this.capacidad = capacidad;
		
		iniciarInventario();
	}
	
	private void iniciarInventario() {
		listaSlot.clear();
		for(int i=0;i<capacidad;i++) {
			listaSlot.add(new Slot("Inventario"));
		}
	}
	
	public Slot getSlotInventario(int index) {
		return listaSlot.get(index);
	}
	
	public void agregarItem(ItemInstance item) {
		if(capacidad>cantidad) {
			listaSlot.get(cantidad).setItem(item);
			cantidad++;
		}
	}
	
	public int agregarItemEnPosicion(ItemInstance item,int index) {
		if(listaSlot.get(index).getItem() != null) {
			return -1;
		}
		listaSlot.get(index).setItem(item);
		return 1;
	}
	
	public void limpiarInventario() {
		listaSlot.clear();
	}

	public ArrayList<Slot> getListaSlot() {
		return listaSlot;
	}
	public int getCantidad() {
		return cantidad;
	}
	
}
