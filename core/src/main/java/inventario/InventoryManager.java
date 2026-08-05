package inventario;

import itemHandling.ItemInstance;

public class InventoryManager {
 
	public static ItemInstance item_seleccionado = null;
	public static void setItemSeleccionado(ItemInstance s) {
		item_seleccionado = s;
	}

	public static ItemInstance getItemSeleccionado() {
		return item_seleccionado;
	}

	public static void intercambio(Slot a, Slot b) {
		
		if(a.isEmpty() && b.isEmpty()) {return;}
			
	
		if(a.getTipo_slot().equals("Inventario") && b.getTipo_slot().equals("Inventario")) {
			
			if(!a.isEmpty() && b.isEmpty()) {
				b.setItem(a.getItem());
				a.setItem(null);
				
				return;
			}
			
			if(a.isEmpty() && !b.isEmpty()) {
				a.setItem(b.getItem());
				b.setItem(null);
				
				return;
			}
			
					
			if(a.getItem().getDefinicion().nombre.equals(b.getItem().getDefinicion().nombre)) {
				if(b.getItem().getDefinicion().stackeable) {
					
					b.getItem().setCantidad(b.getItem().getCantidad() + a.getItem().getCantidad());
					a.setItem(null);
				}
				return;
			}
			
			swap(a,b);
			return;
	    }		

		if(!a.isEmpty() && b.isEmpty()) {
			if(b.getTipo_slot().equals(a.getItem().getDefinicion().tipo) || b.getTipo_slot().equals("Inventario")) {
				b.setItem(a.getItem());
				a.setItem(null);
			}
			return;
		}
		
		if(a.isEmpty() && !b.isEmpty()) {
			if(a.getTipo_slot().equals(b.getItem().getDefinicion().tipo)) {
				a.setItem(b.getItem());
				b.setItem(null);
			}
			return;
		}
		
        if(a.getItem().getDefinicion().tipo.equals(b.getItem().getDefinicion().tipo)) {
				swap(a,b);
				return;
		}
		
	}
	private static void swap(Slot a, Slot b) {
		
		ItemInstance temporal = b.getItem();
		b.setItem(a.getItem());
		a.setItem(temporal);
	}

}
