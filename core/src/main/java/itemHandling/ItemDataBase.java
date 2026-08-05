package itemHandling;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;

public class ItemDataBase {
	private static final ItemDataBase instancia_base = new ItemDataBase();
	
	
	private Map<String,ItemDefinition> itemsById;
	private Random random = new Random();
	
	private ArrayList<LootEntry> conjuntoItems1 = new ArrayList<>();
	private ArrayList<LootEntry> conjuntoItems2 = new ArrayList<>();
	private ArrayList<LootEntry> conjuntoItems3 = new ArrayList<>();
	private ArrayList<LootEntry> conjuntoItems4 = new ArrayList<>();
	
	private ItemDataBase() {
		itemsById = new HashMap<>();
		cargarItems();
		cargarConjuntoItems();
	}
	public ItemInstance obtenerDeConjuntoDeItems1(int index) {
		return crearNuevaInstanciaItem(conjuntoItems1.get(index).itemId);
	}
	public ItemInstance obtenerDeConjuntoDeItems2(int index) {//39
		return crearNuevaInstanciaItem(conjuntoItems2.get(index).itemId);	
	}
	public ItemInstance obtenerDeConjuntoDeItems3(int index) {//36
		return crearNuevaInstanciaItem(conjuntoItems3.get(index).itemId);	
	}
	public ItemInstance obtenerDeConjuntoDeItems4(int index) {//52
		return crearNuevaInstanciaItem(conjuntoItems4.get(index).itemId);	
	}
	
	private void cargarConjuntoItems() {
		
		String contenido = Gdx.files.internal("data/Expediciones.json").readString();
		JsonValue root = new JsonReader().parse(contenido);
		JsonValue viajesJson = root.get("viajes");
		String idcofre;
		
		for(JsonValue viaje = viajesJson.child; viaje != null; viaje = viaje.next) {
			idcofre = viaje.getString("id");
			
			JsonValue items= viaje.get("items");
			
			for(JsonValue item = items.child; item!=null;item = item.next) {
				LootEntry entry = new LootEntry(String.valueOf(item.asInt()),
											   calcularPesoItem(String.valueOf(item.asInt())),
											   calcularRarezaItem(String.valueOf(item.asInt())));
				switch(idcofre) {
				case "viaje1" :conjuntoItems1.add(entry); break;
				case "viaje2" :conjuntoItems2.add(entry); break;
				case "viaje3" :conjuntoItems3.add(entry); break;
				case "viaje4" :conjuntoItems4.add(entry); break;
				default: 
				
				}
				
			}
		}
	}
	private float calcularPesoItem(String id) {
		ItemInstance item = crearNuevaInstanciaItem(id);
		float chance = 0f;
	    switch(item.getRareza()) {
		    case "COMUN": chance = 100f; break;
		    case "RARO": chance = 70f;break;
		    case "EPICO": chance = 20f;break;
		    case "LEGENDARIO": chance = 10f; break;
		    default:
	    }
	    return chance;
	}
	private int calcularRarezaItem(String id) {
		ItemInstance item = crearNuevaInstanciaItem(id);
		int rareza = 1;
		switch(item.getTipo()) {
		case "COMUN": rareza = 1; break;
		case "RARO": rareza = 2;break;
		case "EPICO": rareza = 3;break;
		case "LEGENDARIO": rareza = 4; break;
		default:
		}
		return rareza;
	}

	public ArrayList<LootEntry> obtenerViaje(String viaje) {
		ArrayList<LootEntry> lista = null;
		switch(viaje) {
		case "viaje1": lista = conjuntoItems1; break;
		case "viaje2": lista = conjuntoItems2; break;
		case "viaje3": lista = conjuntoItems3; break;
		case "viaje4": lista = conjuntoItems4; break;
		default:
		}
		return lista;
	}
	
	public ItemInstance rollLoot(float suerte, String viaje) {
		float pesoTotal = 0f;
		ArrayList<LootEntry> lista = obtenerViaje(viaje);
		
		for(LootEntry entry: lista) {
			
			float peso = entry.chance;
			
			if(entry.rareza>1) {
				peso *= (1f + (suerte/100f)*entry.rareza);
			}
			
			pesoTotal += peso;
		}
		
		float roll = random.nextFloat() * pesoTotal;
		float acc = 0f;
		
		for(LootEntry entry: lista) {
			float peso = entry.chance;
			if(entry.rareza>1) {
				peso *= (1f + (suerte/100f)*(entry.rareza-1));
			}
			acc += peso;
			if(roll<acc) {
				return crearNuevaInstanciaItem(entry.itemId);
			}
		}
		return null;
	}
	
	private void cargarItems() {
		try {
		Json json = new Json();
		ItemDataArray data = json.fromJson(ItemDataArray.class, 
										   Gdx.files.internal("data/items.json")
										   );
		
		for(ItemDefinition definition : data.items) {
			itemsById.put(definition.id,definition);
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public ItemDefinition getDefinition(String id) {
		 return itemsById.get(id);
	}
	
	public ItemInstance crearNuevaInstanciaItem(String id) {
		ItemDefinition definition = getDefinition(id);
		if(definition == null) return null;
		return new ItemInstance(definition);
	}

	public ItemInstance getRandomItem() {
	    List<ItemDefinition> items = new ArrayList<>(itemsById.values());
	
	    if (items.isEmpty()) {
	        return null;
	    }
	
	    ItemDefinition elegido = items.get(random.nextInt(items.size()));
	
	    return new ItemInstance(elegido);
	}
	public ItemInstance getItemByPos(int index) {
		List<ItemDefinition> items = new ArrayList<>(itemsById.values());
		ItemDefinition elegido = items.get(index);
		return new ItemInstance(elegido);
	}

	public static ItemDataBase getInstance() {
		return instancia_base;
	}
	
}
