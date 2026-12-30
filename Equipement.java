package Labo;

public class Equipement {
	private String reference;
	private String designation;
	private String etat;
	
	public Equipement(String reference, String designation, String etat) {
		this.reference=reference;
		this.designation=designation;
		this.etat=etat;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getEtat() {
		return etat;
	}

	public void setEtat(String etat) {
		this.etat = etat;
	}
	public void afficher(String refence, String désignation,String etat) {
		this.reference=reference;
		
		
	}


	@Override
	public String toString() {
		return "Equipement [reference=" + reference + ", designation=" + designation + ", etat=" + etat + "]";
	}
	

}
