package NEGOZIO_main;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Scanner;

//import com.sun.jdi.connect.spi.Connection;

import CONTO.*;
import GESTIONE_FILE.*;
import PIANTA.*;
import PIANTA.Pianta.Grandezza;
import POSIZIONE.*;



//cosa manca: PLANOGRAMMA NEGOZIO -> FILE - DATABASE

public class NegozioMain {
	public static void main(String[] args) {
		
		// === OGGETTI - VARIABILI- ARRAYLIST ===
			//ogetto scanner
			Scanner scan = new Scanner(System.in);
			
			//variabile per la connessione
			Connection conn=null;
			
			//OGGETTO per la gestione del DATABASE
			GestioneDatabase gestioneDatabase = new GestioneDatabase();
			
			//OGGETTO per il NEGOZIO
			Negozio negozio = new Negozio();
			
			//ARRAYLIST per le TABELLA del DATABASE
			ArrayList<Pianta> totPiante = new ArrayList<Pianta>();
		    ArrayList<Famiglia> famiglie = new ArrayList<Famiglia>();
		    
		    //variabile che verifica se i dati sono stati caricati correttamente
		    boolean caricati = true;
		// ==========
		
		    
		    
		// === COLLEGO il PROGRAMMA alla JDBC ===
		try {
			//poichè ho configurato path la jdbc verrà vista anche se in altro progetto
			Class.forName("org.hsqldb.jdbc.JDBCDriver" );
		} catch (Exception e) {
		    System.err.println("ERROR: failed to load HSQLDB JDBC driver.");
		    e.printStackTrace();
		    return;
		}
		
		
		// === RECUPERO DATI DA DATABASE ===
		Object[] arrayPassaggio =  gestioneDatabase.recuperaDatiDB();
		if (arrayPassaggio != null) {
		    // Estraggo le liste facendo il cast
			totPiante = (ArrayList<Pianta>) arrayPassaggio[0];
			famiglie = (ArrayList<Famiglia>) arrayPassaggio[1];   
			
			// Creo il negozio passandogli i dati
			negozio = new Negozio(totPiante, famiglie);
		} else {
		    System.out.println("Errore nel caricamento dei dati dal database.");
		    caricati = false;
		}		
		
		
		// === RIEMPIO gli SCAFFALI
		for(Pianta pianta: totPiante){
			//recuoero la poszionee
			String[] parti = pianta.getPosizione().split(",");
	    	int idScaffale = Integer.parseInt(parti[0]);
	    	int idGradino = Integer.parseInt(parti[1]);
	    	int idPosizione = Integer.parseInt(parti[2]);
	    	
	    	//inserisco la pianta all'interno della sua posizione
	    	negozio.getScaffali()[idScaffale-1].getGradini()[idGradino-1].getPiantePerGradino()[idPosizione-1] = pianta;			
		}

		
		// === MAIN ===		
		if(caricati) {
			//messaggio di benvenuto
	        System.out.println("Benvenuto nel gestionale del negozio UN FIORE PER TUTTI! :)");
	        
	        //chiedo all'utente (il titolare o un suo dipendente) cosa vuole fare      
	        boolean continua = true;//variabile per continuare il ciclo      
	        while(continua) {	//ciclo che continua fino a quando l'utente non decide di uscire
		        System.out.println("\nCosa vuoi fare?");
		        System.out.println(" - GESTIRE il CATALOGO delle PIANTE -> digita G");
		        System.out.println(" - VENDERE una PIANTA -> digita V");
		        System.out.println(" - VISUALIZZARE il PLANOGRAMMA del NEGOZIO -> digita P");
		        System.out.println("SALVARE le modifiche e uscire dal programma -> digita EXIT");
		        //faccio inserire la scelta all'utente
		        System.out.print(" SCELTA: ");
		        String scelta = scan.nextLine().toUpperCase();
		        
		        //in base alla scelta dell'utente avviene una data cosa
		        switch(scelta){
		        	case "G":
		        		negozio.negozio();
		        		break;
		        	case "V":
		        		negozio.venditaPianta();
		        		break;
		        	case "P":
		        		negozio.visualizzaPlanogramma();
		        		break;
		        	case "EXIT":
		        		System.out.println("\nSei uscito dal gestionale del negiozio UN FIORE PER TUTTI.");
		        		System.out.println("\nARRIVEDERCI! :)");
		        		continua = false;
		        		break;
		        	default:
		        		System.out.println("\nCiò che hai inserito non è un opzione valida!");
		        }
		       
	        }
		}
        
       
        // === CHIUSRA - SALVA DATABASE ===
		gestioneDatabase.salvaModifiche(negozio.getTotPiante(), negozio.getFamiglie());
        
        
        
        
    }
}
