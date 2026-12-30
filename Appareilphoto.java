package Labo;

public class Appareilphoto extends Equipement{
	int mega;
	public Appareilphoto(int mega,String reference,String designation,String  etat) {
		super(reference,designation, etat);
		this.mega=mega;
		
	}
	public int getMega() {
		return mega;
	}
	public void setMega(int mega) {
		this.mega = mega;
	}
	
	

}
