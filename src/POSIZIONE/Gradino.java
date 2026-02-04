package POSIZIONE;

import PIANTA.*;

public class Gradino {

    public int nMaxGradini = 5;
    public int nMaxPiantePerGradino = 10;
    public boolean pieno = false;
    //array di gradini
    public Pianta[] piantePerGradino = new Pianta[nMaxPiantePerGradino];
    

    // Costruttore vuoto
    public Gradino() {
    	
    }

    // Getter e Setter
    public int getnMaxGradini() {return nMaxGradini;}
    public void setnMaxGradini(int nMaxGradini) {this.nMaxGradini = nMaxGradini;}
    public int getnMaxPiantePerGradino() {return nMaxPiantePerGradino;}
	public void setnMaxPiantePerGradino(int nMaxPiantePerGradino) {this.nMaxPiantePerGradino = nMaxPiantePerGradino;}
	public Pianta[] getPiantePerGradino() {return piantePerGradino;}
	public void setPiantePerGradino(Pianta[] piantePerGradino) {this.piantePerGradino = piantePerGradino;}    
    public boolean isPieno() {return pieno;}
	public void setPieno(boolean pieno) {this.pieno = pieno;}

	
	//controlla se il gradino è pieno
	public void controllaPieno() {
		
		//setto il pieno in true 
		this.pieno = true;
		
		//se anche solo una posizione risulta null, il parametro pieno ritorna false
        for (Pianta p : piantePerGradino) {
            if (p == null) {
                this.pieno = false;
                return;
            }
        }
        
    }
}