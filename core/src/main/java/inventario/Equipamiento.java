package inventario;

import java.util.ArrayList;

public class Equipamiento{
  private ArrayList<Slot> lista_equipamiento = new ArrayList<>();
  public int cantidad, capacidad = 8;
  
  public Equipamiento() {
	  iniciarEquipamiento();
  }
  
  private void iniciarEquipamiento() {
	  lista_equipamiento.add(new Slot("CASCO"));
	  lista_equipamiento.add(new Slot("PECHERA"));
	  lista_equipamiento.add(new Slot("ARMA"));
	  lista_equipamiento.add(new Slot("ANILLO"));
	  lista_equipamiento.add(new Slot("BOTAS"));
	  lista_equipamiento.add(new Slot("CADENA"));
	  lista_equipamiento.add(new Slot("GUANTES"));
	  lista_equipamiento.add(new Slot("ARMA SECUNDARIA"));
  }

  public ArrayList<Slot> getLista_equipamiento() {
	return lista_equipamiento;
  }

}
