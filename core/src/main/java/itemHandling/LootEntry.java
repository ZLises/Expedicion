package itemHandling;

public class LootEntry {
	public String itemId;
	public float chance;
	public int rareza;
	
	public LootEntry(String itemId, float chance, int rareza) {
		super();
		this.itemId = itemId;
		this.chance = chance;
		this.rareza = rareza;
	}
	
	
}
