package POSIZIONE;
import java.util.ArrayList;

public class Scaffale {
	
	//creo l'oggetto per il gradino
	Gradino gradinoFinto = new Gradino();
			
	
	//ATTRIBUTI
	public int nMaxScaffali = 5;
	//array di gradini
    Gradino[] gradini = new Gradino[gradinoFinto.getnMaxGradini()];
    public boolean pieno = false;

    //COSTRUTTORE
    public Scaffale() {
    	//aggiungo tot gradini (numero che corrisponde a nMaxGradini) di classe gradino all'array gradini
    	for (int i = 0; i < gradini.length; i++) {
    		Gradino gradino = new Gradino();
    	    gradini[i] = gradino;
    	}
    }

    //GETTER e SETTER
    public int getnMaxScaffali() {return nMaxScaffali;}
    public void setnMaxScaffali(int nMaxScaffali) {this.nMaxScaffali = nMaxScaffali;} 
    public Gradino[] getGradini() {return gradini;}
	public void setGradini(Gradino[] gradini) {this.gradini = gradini;}
	public boolean isPieno() {return pieno;}
	public void setPieno(boolean pieno) {this.pieno = pieno;}


	
	
	//SCAFFALE A GRADINI
    public void scaffaleAGradini() {
    	//setto il parametro pieno in true
    	this.pieno = true;
    	
    	//prima faccio partire la funzione per verificare se i gradini sono pieni
    	for(int i = 0; i < gradinoFinto.getnMaxGradini(); i++) {
  			gradini[i].controllaPieno();
  		}
    	
    	//poi verifico se tutti i gradini di questo scaffale sono pieni
    	//se anche uno solo dei gradini di questo scaffale risulta come pieno=false allora risetto il parametro pieno di questo scaffale in false
    	for(Gradino g: gradini) {
    		if(g.isPieno() == false) {
    			this.pieno=false;
    		}
    	}
    	
    }
}
