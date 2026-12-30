package Labo;

public class Imprimante extends Equipement {
	String technologie;
	public Imprimante(String technologie,String reference,String designation,String etat){
		super(reference,designation, etat);
		this.technologie=technologie;
		
	}
	public String getTechnologie() {
		return technologie;
	}
	public void setTechnologie(String technologie) {
		this.technologie = technologie;
	}
	@Override
	public String toString() {
		return "Imprimante [technologie=" + technologie + "]";
	}
	
	
	

}
