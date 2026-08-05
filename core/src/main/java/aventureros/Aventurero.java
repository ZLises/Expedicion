package aventureros;

public class Aventurero {
 
	private static Aventurero aventurero = new Aventurero();
	
	private int oro=0;
	private int poder=0;
	private int suerte=0;
	
	private Aventurero() {}
	
	public static Aventurero getAventurero() {
		return aventurero;
	}

	public int getOro() {
		return oro;
	}

	public void setOro(int oro) {
		this.oro = oro;
	}

	public int getPoder() {
		return poder;
	}

	public void setPoder(int poder) {
		this.poder = poder;
	}

	public int getSuerte() {
		return suerte;
	}

	public void setSuerte(int suerte) {
		this.suerte = suerte;
	}
	
	
	
}
