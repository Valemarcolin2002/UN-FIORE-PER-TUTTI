package PIANTA;

public class Pianta {

	//attributi
    public int idPianta;
    public String nomeComune;
    public String nomeScentifico;
	public Famiglia famiglia;
    public String specie;
    public double prezzo;
    public Grandezza grandezza;
    public String posizione;
    
	// Enum per grandezza
    public enum Grandezza {
        PICCOLA,
        MEDIA,
        GRANDE
    }

    // Costruttore vuoto
    public Pianta() {
    }

    // Costruttore con parametri
    public Pianta(int idPianta, String nomeComune, String nomeScentifico, Famiglia famiglia, String specie, double prezzo, Grandezza grandezza, String posizione) {
        this.idPianta = idPianta;
        this.nomeComune = nomeComune;
        this.nomeScentifico = nomeScentifico;
        this.famiglia = famiglia;
        this.specie = specie;
        this.prezzo = prezzo;
        this.grandezza = grandezza;
        this.posizione = posizione;
    }
    
	

	//getter e setter
    public int getIdPianta() {return idPianta;}
	public void setIdPianta(int idPianta) {	this.idPianta = idPianta;}
	public String getNomeComune() {return nomeComune;}
	public void setNomeComune(String nomeComune) {this.nomeComune = nomeComune;}
	public String getNomeScentifico() {return nomeScentifico;}
	public void setNomeScentifico(String nomeScentifico) {this.nomeScentifico = nomeScentifico;}
	public Famiglia getFamiglia() {	return famiglia;}
	public void setFamiglia(Famiglia famiglia) {this.famiglia = famiglia;}
	public String getSpecie() {	return specie;}
	public void setSpecie(String specie) {	this.specie = specie;}
	public double getPrezzo() {	return prezzo;}
	public void setPrezzo(double prezzo) {	this.prezzo = prezzo;}
	public Grandezza getGrandezza() {	return grandezza;}
	public void setGrandezza(Grandezza grandezza) {	this.grandezza = grandezza;}
	public String getPosizione() {return posizione;}
	public void setPosizione(String posizione) {this.posizione = posizione;}
	
	//PIANTA
	public void pianta() {
		
	}

}