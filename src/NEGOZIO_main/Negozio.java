
package NEGOZIO_main;

import POSIZIONE.*;
import java.util.Scanner;
import java.util.ArrayList;
import PIANTA.*;
import PIANTA.Pianta.Grandezza;
import java.util.Collections;
import java.util.Comparator;


public class Negozio {
	//ogetto scanner
	Scanner scan = new Scanner(System.in);
	
	//creo l'oggetto per lo scaffale
	Scaffale scaffaleFinto = new Scaffale();
	
	
	
	
	//ATTRIBUTI
	//array di scaffali
    Scaffale[] scaffali = new Scaffale[scaffaleFinto.getnMaxScaffali()];
    //arrayList di tutte le piante 
    ArrayList<Pianta> totPiante = new ArrayList<Pianta>();
    //arrayList di tutte le famiglie
    ArrayList<Famiglia> famiglie = new ArrayList<Famiglia>();
    //arrayList per il carrello -> NON SALVO NEL DATABASE PERCHE è TEMPORANEO!!!!!!
    ArrayList<Pianta> carrello = new ArrayList<Pianta>();

    //COSTRUTTORE VUOTO
    public Negozio() {}
    
    //COSTRUTTORE 
    public Negozio(ArrayList<Pianta> totPiante, ArrayList<Famiglia> famiglie) { 	  			
        this.totPiante = totPiante;
        this.famiglie = famiglie;
    	
    	//aggiungo tot scaffali (numero che corrisponde a nMaxScaffali) di classe scaffale all'array scaffali
    	for (int i = 0; i < scaffali.length; i++) {
    		Scaffale scaffale = new Scaffale();
    	    scaffali[i] = scaffale;
    	}
    }
  
    
    
	// GETTER E SETTER
    public Scaffale[] getScaffali() {return scaffali;}
	public void setScaffali(Scaffale[] scaffali) {this.scaffali = scaffali;}
	public ArrayList<Pianta> getTotPiante() {return totPiante;}
	public void setTotPiante(ArrayList<Pianta> totPiante) {this.totPiante = totPiante;}
	public ArrayList<Famiglia> getFamiglie() {return famiglie;}
	public void setFamiglie(ArrayList<Famiglia> famiglie) {this.famiglie = famiglie;}

	
	
    
    //  ===== GESTIONE MENU PRINCIPALE =====
	
	//ORGANIZZAZIONE NEGOZIO
    public void negozio() {
    	System.out.println("\nGESTIONE CATALOGO PIANTE");
        
        //chiedo all'utente  cosa vuole fare      
        boolean continua = true;//variabile per continuare il ciclo      
        while(continua) {	//ciclo che continua fino a quando l'utente non decide di uscire
	        System.out.println("\nCosa vuoi fare?");
	        System.out.println(" - INSERIRE una NUOVA PIANTA -> digita I");
	        System.out.println(" - MODIFICARE una PIANTA -> digita M");
	        System.out.println(" - RIMUOVERE una PIANTA -> digita R");
	        System.out.println(" - VISUALIZZARE le PIANTE -> digita V");
	        System.out.println(" - CERCARE una PIANTA -> digita C");
	        System.out.println("Uscire dalla gestione del catalogo delle piante -> digita BACK");
	        //faccio inserire la scelta all'utente
	        System.out.print(" SCELTA: ");
	        String scelta = scan.nextLine().toUpperCase();
	        
	        //in base alla scelta dell'utente avviene una data cosa
	        switch(scelta){
	        	case "I":		//inserisci pianta
	        		//faccio partire la funzione per controllare se gli scaffali e i gradini sono pieni, e nel caso settarli come pieni
	        		controllaPieno();
	        		
	        		//controllo se il negozio è pieno, ovvero se tutti gli scaffali sono pieni
	        		boolean negozioPieno = true;
	        		//se anche un solo scaffale risulta non pieno (pieno=false), allora negozioPieno diventa false (per questo inizio con negozioPieno=true)
	        		for(Scaffale s: scaffali) {
	        			if(s.isPieno()==false) {
	        				negozioPieno=false;
	        			}
	        		}
	        		//se il negozio non è pieno allora faccio partire la funzione per far inserire una pianta
	        		if(negozioPieno == false) {
	        			inserisciPianta();
	        		}else {
		        		System.out.println("\nIl negozio è pieno, non puoi inserire più nessuna pianta fino quando non ne vendi o elimini una.");
	        		}
	        		
	        		break;
	        	case "M":		//modifica pianta     		
	        		 //faccio partire la funzione per controllare se gli scaffali e i gradini sono pieni, e nel caso settarli come pieni
	        		controllaPieno();
	        		
	        		//verifico se l'elenco delle piante è vuoto, nel caso non posso far modificare piante
	        		if(totPiante.isEmpty()) {
		        		System.out.println("\nNon ci sono piante nel negozio, quindi non ci sono piante da modificare.");
	        		}else {
	        			//funzione per modificare le piante
		        		modificaPianta();
	        		}	        		
	        		break;
	        	case "R": 		//rimuovi pianta
	        		//verifico se l'elenco delle piante è vuoto, nel caso non posso far eliminare piante
	        		if(totPiante.isEmpty()) {
		        		System.out.println("\nNon ci sono piante nel negozio, quindi non ci sono piante da rimuovere.");
	        		}else {
	        			//funzione per eliminare le piante
	        			rimuoviPianta();
	        		}	 
	        		
	        		break;
	        	case "V": 		//visualizza piante
	        		visualizzaPiante();
	        		break;
	        	case "C": 		//ricerca piante
	        		ricercaPianta();
	        		break;
	        	case "BACK":	//esci da gestione negozio
	        		System.out.println("\nSei uscito dal gestionale del negiozio UN FIORE PER TUTTI.");
	        		System.out.println("\nARRIVEDERCI! :)");
	        		continua = false;
	        		break;
	        	default:		//digitazione sbagliata
	        		System.out.println("\nCiò che hai inserito non è un opzione valida!");
	        }
	       
        }
    }
    
    //VENDITA PIANTA
    public void venditaPianta() {
    	boolean continua = true;
    	while(continua) {
	    	System.out.println("\nVENDITA PIANTE:");
	    	System.out.println("\nCosa vuoi fare?");
			System.out.println(" - VISUALIZZARE le PIANTE -> digita V");
		    System.out.println(" - CERCARE una PIANTA -> digita C");
		    System.out.println(" - AGGIUNGERE una PIANTA al CARRELLO -> digita A"); //NON MOSTRO LE PIANTE, OPZIONE BACK PER TORNARE INDIETRO SENZA AGGIUNGERE PIANTE
		    System.out.println(" - RIMUOVERE una PIANTA dal CARRELLO -> digita R");	//MOSTRO LE PIANTE NEL CARRELLO, OPZIONE BACK PER TORNARE INDIETRO SENZA RIMUOVERE PIANTE
		    System.out.println(" - VISUALIZZARE il CARRELLO -> digita VC");
		    System.out.println(" - ELIMINARE il CARRELLO (annullare il conto) -> digita E");
		    System.out.println(" - PAGARE il CONTO -> digita P");					//MOSTRO TUTTE LE PIANTE NEL CARRELLO -> OPZIONE CONFERMA O BACK SENZA PAGARE
		    System.out.println("Uscire da vendita piante -> digita BACK");	
		    System.out.print(" SCELTA: ");	
		    String scelta = scan.nextLine().toUpperCase();
		    
		    switch(scelta) {
		    	
		    	case "V":		//visualizza piante
		    		visualizzaPiante();
		    		break;
		    	case "C":		//ricerca piante
		    		ricercaPianta();
		    		break;
		    	case "A":		//aggiungi pianta al carrello
				    System.out.println("\nAGGIUNGI PIANTA al CARRELLO:");	
		    		String aggiungiRimuoviA = "A";
		    		aggiungiRimuoviPiantaCarrello(aggiungiRimuoviA);
		    		break;
		    	case "R":		//rimuovi pianta dal carrello
				    System.out.println("\nRIMUOVI PIANTA dal CARRELLO:");	
		    		String aggiungiRimuoviR = "R";
		    		aggiungiRimuoviPiantaCarrello(aggiungiRimuoviR);
		    		break;
		    	case "VC":		//visualizzare il carrello
		    		visualizzaCarrello();
		    		//calcolo il totale
		        	double totaleV = 0;
		        	for(Pianta p: carrello){
		        		totaleV = totaleV + p.getPrezzo();
		        	}
		        	
		        	System.out.println("TOTALE: " + totaleV + "€");
		    		break;
		    	case "E":		//eliminare il conto
		    		visualizzaCarrello();
		    		//calcolo il totale
		        	double totaleE = 0;
		        	for(Pianta p: carrello){
		        		totaleE = totaleE + p.getPrezzo();
		        	}
		        	
		        	System.out.println("TOTALE: " + totaleE + "€");
		        	
		        	//elimino il conto
				    System.out.println("\nSei sicuro di voler eliminare il conto? (digita SI o NO)");
				    
				    boolean continuaE = true;
			    	while(continuaE) {
			    		System.out.print(" CONFERMA: ");	
			        	String conferma = scan.nextLine().toUpperCase();
			        	
			        	if(conferma.equalsIgnoreCase("SI")) {
			        		carrello.clear();
			        		continuaE = false;
			        		System.out.println("\nHai svuotato il carrello.");
			        	}else if(conferma.equalsIgnoreCase("BACK")) {
			        		continuaE = false;
			        		System.out.println("\nSei tornato indietro senza svuotare il carrello.");
			        	}else {
			        		
			        	}
			    		
			    	}
				    

		    		break;
		    	case "P":		//paga il conto
		    		pagaConto();
		    		break;
		    	case "BACK":	//esci dalla vendita di piante		    		
				    System.out.println("\nSei uscito da vendita piante.");	
		    		break;
		    	default:	//digitazione sbagliata
				    System.out.println("\nCiò che hai inserito non è un opzione valida.");	

		    }
		    
    	}
    }
    
    //VISUALIZZA PLANOGRAMMA NEGOZIO -> new
    public void visualizzaPlanogramma() {
    	Gradino gradinoFinto = new Gradino();
    	System.out.println("\n                                PLANOGRAMMA NEGOZIO:");
    	for(int Nscaffale = 0; Nscaffale<scaffaleFinto.getnMaxScaffali(); Nscaffale++) {
        	System.out.println("\n          SCAFFALE " + (Nscaffale+1) + ":");
        	       	
        	for(int Ngradino = 0; Ngradino<gradinoFinto.getnMaxGradini(); Ngradino++) {
        		
        		System.out.print("\nGRADINO " + (Ngradino+1) + ": |");
        		
        		for(int Nposizione = 0; Nposizione< gradinoFinto.getnMaxPiantePerGradino(); Nposizione++) {
        			if(scaffali[Nscaffale].getGradini()[Ngradino].getPiantePerGradino()[Nposizione] == null) {
        				System.out.print(" " + (Nposizione+1) + ") - |");
        			}else {
        				System.out.print(" " + (Nposizione+1) +") (id:" + scaffali[Nscaffale].getGradini()[Ngradino].getPiantePerGradino()[Nposizione].getIdPianta() + ") " +  scaffali[Nscaffale].getGradini()[Ngradino].getPiantePerGradino()[Nposizione].getNomeScentifico() + " |");
        			}
        			
        		}
        		
        	}
    		
        	System.out.println("");
    	}
    }
    
    
    
    // ===== GESTIONE CARRELLO =====
    
    //AGGIUNGI / RIMUOVI PIANTA DAL CARRELLO
    public void aggiungiRimuoviPiantaCarrello(String aggiungiRimuovi) {
    	boolean continua = true;
		while (continua) {
			//nel caso devo rimuovere una pianta dal carrello mostro le piante nel carrello
			if(aggiungiRimuovi.equalsIgnoreCase("R")) {
				visualizzaCarrello();
			}
			
			System.out.println("\nInserisci l'id della pianta che vuoi " + (aggiungiRimuovi.equalsIgnoreCase("A") ? "aggiungere al" :  "rimuovere dal") + " carrello.");
    		System.out.println("Se vuoi tornare indietro senza " + (aggiungiRimuovi.equalsIgnoreCase("A") ? "aggiungere" :  "rimuovere") + "nessuna pianta" + (aggiungiRimuovi.equalsIgnoreCase("A") ? "al" :  "dal") + " carrello, digita BACK.");
    		System.out.print(" ID PIANTA: ");
    		String inputA = scan.nextLine();
    		
            try {
            	// Tentativo 1: Vediamo se è un numero
                int idInserito = Integer.parseInt(inputA);
                boolean trovata = false;

                //controllo se devo aggiungere o rimuovere la pianta dal carrello
                
                //AGGIUNGO
                if(aggiungiRimuovi.equalsIgnoreCase("A")){	
                	boolean giaPresente = false;
                	//controllo se la pianta che si vuole aggiungere al carrello è gia presente nel carrello
                	for(Pianta p : carrello) {
            			if (p.getIdPianta() == idInserito) {	                            
                            giaPresente = true;
                            trovata = true;
                            break;
                        }
            		}
                	
                	//se la pianta non è presente nel carrello l'aggiungo al carrello
                	if(giaPresente) {
                		System.out.println("\nLa pianta con id " + idInserito + "è già presente nel carrello");
                	}else {
                	    for (Pianta p : totPiante) {
	                        if (p.getIdPianta() == idInserito) {	                            
	                            trovata = true;
	                            
	                            //aggiungo la pianta al carrello
	                            carrello.add(p);
	                            
	                            
	                            System.out.println("\nHai aggiunto la pianta " + p.getNomeScentifico() + " - id: " + p.getIdPianta() + " al carrello.");
	                            //esco dal ciclo
	                            continua=false;
	                            break;
	                        }
	                	 }
                    }
                	
                //RIMUOVO	
                }else if(aggiungiRimuovi.equalsIgnoreCase("R")){		
                	//controllo se il carrello è vuoto
                	if(carrello.isEmpty()) {
                		trovata = true;
                		continua = false;
                		System.out.println("\nIl carrello è vuoto.");
                		System.out.println("Non puoi rimuovere nessuna pianta.");
                	}else {
                		for(Pianta p : carrello) {
                			if (p.getIdPianta() == idInserito) {	                            
                                trovata = true;
                                
                                //rimuovo la pianta dal carrello
                                carrello.remove(p);
                                
                                
                                System.out.println("\nHai rimosso la pianta " + p.getNomeScentifico() + " - id: " + p.getIdPianta() + "dal carrello.");
                                //esco dal ciclo
                                continua=false;
                                break;
                            }
                		}
                	}
                }
                

                //se non ho trovato nessuna pianta avviso che non c'è nessuna pianta con quell'id
                if (trovata == false) {
                	System.out.println("\nNon è presente nessuna pianta con questo ID.");
                }
                
            } catch (Exception e) {
            	// Tentativo 2: Se non è un numero, controllo se è uguale "back"
                if (inputA.equalsIgnoreCase("BACK")) {
                    continua = false;
                    System.out.println("\nSei uscito da aggiungi pianta al carrello.");
                } else {
                    System.out.println("\nCiò che hai inserito non è un'opzione valida.");
                }
            }
        }
    }
    
    //VISUALIZZA CARRELLO
    public void visualizzaCarrello() {
    	int n = 0;
    	System.out.println("\nCARRELLO:");	
    	for(Pianta p: carrello) {
    		n++;
    		visualizzaSingolaPianta(n, p);
    	}
    	
    }
    
    //PAGA CONTO
    public void pagaConto() {
    	System.out.println("\nPAGA CONTO:");
    	visualizzaCarrello();
    	
    	//calcolo il totale
    	double totale = 0;
    	for(Pianta p: carrello){
    		totale = totale + p.getPrezzo();
    	}
    	
    	System.out.println("TOTALE: " + totale + "€");
    	
    	System.out.println("\nVuoi CONFERMARE (digita C) o TORNARE INDIETRO (digita BACK).");
    	System.out.println("N.B. -> Se confermi il pagamento del conto tutte le piante nel carrello verranno definitivamente eliminate dal negozio.");
    	
    	boolean continua = true;
    	while(continua) {
    		System.out.print(" CONFERMA: ");	
        	String conferma = scan.nextLine().toUpperCase();
        	
        	switch(conferma) {
        		case "C":
        			
        			for(Pianta p : carrello) {
        				
        				//elimino la pianta dalla posizione
        		    	String[] parti = p.getPosizione().split(",");
        		    	int idScaffale = Integer.parseInt(parti[0]);
        		    	int idGradino = Integer.parseInt(parti[1]);
        		    	int idPosizione = Integer.parseInt(parti[2]);
        		    	scaffali[idScaffale -1].getGradini()[idGradino-1].getPiantePerGradino()[idPosizione -1] = null;
        		    	//elimino le piante dall'array list delle piante
        		    	totPiante.removeIf(pianta -> pianta.getIdPianta() == p.getIdPianta());
        		    	
        			}
        			
        			//svuoto il carrello
        			carrello.clear();
        			
        			//messaggio di conferma pagamento
        			System.out.println("\nHai effettuato il pagamento.");
        			System.out.println("Il totale è: " + totale);
        			
        			continua = false;
        			break;
        		case "BACK":
        			continua = false;
        			System.out.println("\nSei uscito da paga conto senza completare il pagamento.");
        			break;
        		default:
        			
        			System.out.println("\nCiò che hai inserito non è un opzione valida.");        	}
    		
    	}
    	


    }
    
    
    
    
    
    // ===== GESTIONE PIANTE =====
    
	// INSERISCI PIANTA
    public void inserisciPianta() {
    	System.out.println("\nINSERISCI PIANTA");
    	
    	//dati che mi servono per creare una nuova pianta
    	int id;
    	String nomeComune;
    	String nomeScentifico;
    	Famiglia famiglia = new Famiglia();
    	String specie;
    	double prezzo = 0;
    	Grandezza grandezza = null;
    	String posizione;
    	
    	//ID  	
    	//per sicurezza riordino le piante in base all'id: dal più basso al più alto
		totPiante.sort(Comparator.comparingDouble(Pianta::getIdPianta));	
    	if (totPiante.isEmpty()) {
    	    id = 1;
    	} else {
    	    id = totPiante.get(totPiante.size() - 1).getIdPianta() + 1;
    	}
    	
    	//NOME COMUNE 
    	System.out.print("\nNOME COMUNE: ");
    	nomeComune = scan.nextLine();
    	
    	//NOME SCENTIFICO 
    	System.out.print("\nNOME SCENTIFICO: ");
    	nomeScentifico = scan.nextLine();
    	
    	//FAMIGLIA
    	System.out.println("\nFAMIGLIA: ");
    	System.out.println(" - Assegna alla pianta una famiglia già esistente -> digita E");
    	System.out.println(" - Crea una nuova famiglia da assegnare alla pianta -> digita N");
    		
    	boolean continuaFamiglia = true;
    	while(continuaFamiglia) {
    		System.out.print(" SCELTA: ");
    		String sceltaFamiglia = scan.nextLine().toUpperCase();
    		
    		switch(sceltaFamiglia) {  			
    			case "N":		//CREA FAMIGLIA (e poi assegnala alla pianta)
    				famiglia = creaFamiglia();
    				continuaFamiglia = false;
    				break;
    			case "E":		//SCEGLI FAMIGLIA
    				String nome = " "; //serve per far capire a scegli famiglia che devo selezionarla dall'elenco			
    				//controllo se l'elenco delle famiglie è vuoto, nel caso in cui lo sia gli faccio creare una famiglia
    				if(famiglie.isEmpty()) {
    					System.out.println("\nNon c'è nessuna famiglia salvata nell'elenco");
    					famiglia = creaFamiglia();   					
    				}else {
    					famiglia = scegliFamiglia(nome);
    				}
    				continuaFamiglia = false;
    				break;
    			default:
    				System.out.println("\nCiò che hai inserito non è un opzione valida!");
    		}
    	}
    	
    	//SPECIE
    	System.out.print("\nORDINE: ");
    	specie = scan.nextLine();
    	
    	//PREZZO
    	System.out.print("\nPREZZO: ");
    	
    	boolean valido = true;
    	while (valido) {
    	    try {
    	        prezzo = Double.parseDouble(scan.nextLine());

    	        if (prezzo >= 0.01) {
    	            valido = false;
    	        } else {
    	            System.out.println("\nInserisci un prezzo valido (>= 0.01).");
    	        }

    	    } catch (NumberFormatException e) {
    	        System.out.println("\nCiò che hai inserito non è un numero!");
    	    }
    	}
    	
    	
    	//GRANDEZZA
    	System.out.println("\nGRANDEZZA: ");
    	System.out.println(" - PICCOLA -> digita S");
    	System.out.println(" - MEDIA -> digita M");
    	System.out.println(" - GRANDE -> digita L");
    	
    	boolean valida = true;
    	while (valida) {
    		System.out.print(" SCELTA: ");
    	    String scelta = scan.nextLine().toUpperCase();

    	    switch (scelta) {
    	        case "S":
    	            grandezza = Grandezza.PICCOLA;
    	            valida = false;
    	            break;
    	        case "M":
    	            grandezza = Grandezza.MEDIA;
    	            valida = false;
    	            break;
    	        case "L":
    	            grandezza = Grandezza.GRANDE;
    	            valida = false;
    	            break;
    	        default:
    	            System.out.println("\n ciò che hai inserito non è un opzione valida.");
    	    }
    	}

    	
    	
    	
    	//POSIZIONE
    	System.out.println("\nPOSIZIONE: ");
    	
    	//faccio scegliere lo scaffale, il gradino e la posizione
    	int idScaffaleScelto = scegliScaffale();	//scelgo lo scaffale
    	int idGradinoScelto = scegliGradino(idScaffaleScelto);	//scelgo il gradino
    	int idPosizioneScelta = scegliPosizione(idScaffaleScelto, idGradinoScelto);	//scelgo la posizione sul gradino
    	
    	//assegno la posizione alla pianta
    	posizione = Integer.toString(idScaffaleScelto + 1) + "," + Integer.toString(idGradinoScelto + 1) + "," + Integer.toString(idPosizioneScelta + 1);
    	
    	//CREO LA PIANTA
    	Pianta pianta = new Pianta(id,nomeComune, nomeScentifico, famiglia, specie, prezzo, grandezza, posizione);
    	
    	//AGGIUNGO LA PIANTA ALL'ARRAYLIST DELLE PIANTE TOTALI
    	totPiante.add(pianta);
    	
    	//INSERISCO LA PIANTA NELLA POSIZIONE SCELTA DEL GRADINO SCELTO DELLO SCAFFALE SCELTO
    	scaffali[idScaffaleScelto].getGradini()[idGradinoScelto].getPiantePerGradino()[idPosizioneScelta] = pianta;
   
    	//MESSAGGIO DI CONFERMA
    	System.out.println("\nHai inserito la pianta " + nomeScentifico + " correttamente.");
    	System.out.println("L'hai inserita nello scaffale " + (idScaffaleScelto + 1) + ", nel gradino " + (idGradinoScelto +1) + ", nella posizione " + (idGradinoScelto+1));
    	
    }
    
    //MODIFICA  PIANTA
    public void modificaPianta() {
    	
    	System.out.println("\nMODIFICA PIANTA: ");
    	
    	//faccio scegliere la pianta da modificare
    	String caratt = "M"; //per indicare che il richiamo della funzione scegliPianta() viene da modificaPianta()
    	Pianta PiantaScelta = scegliPianta(caratt); //faccio scegliere la pianta da modificare
    	
    	//chiedo che cosa vuole modificare della pianta scelta
    	boolean continua = true;
    	while(continua) {
    		System.out.println("\nCosa vuoi modificare della pianta " + PiantaScelta.getIdPianta() + " - " + PiantaScelta.getNomeScentifico());
    		System.out.println(" - NOME COMUNE: " + PiantaScelta.getNomeComune() + " -> digita NC");
    		System.out.println(" - NOME SCENTIFICO: " + PiantaScelta.getNomeScentifico()  + " -> digita NS");
    		System.out.println(" - FAMIGLIA: " + PiantaScelta.getFamiglia().getNome()  + " -> digita FA");
    		System.out.println(" - ORDINE: " + PiantaScelta.getSpecie()  + " -> digita OR");
    		System.out.println(" - PREZZO: " + PiantaScelta.getPrezzo()  + " -> digita PR");
    		System.out.println(" - GRANDEZZA: " + PiantaScelta.getGrandezza() + " -> digita GR");
    		System.out.println(" - POSIZIONE: " + PiantaScelta.getPosizione()  + " -> digita PO");  
    		System.out.println("Uscire da modifica pianta -> digita back");
    		System.out.print(" SCELTA: ");
    		String scelta = scan.nextLine().toUpperCase();
    		
    		switch(scelta) {
    			//NOME COMUNE
    			case "NC":
    				System.out.print("\nNUOVO NOME COMUNE: ");
    				String nuovoNomeComune = scan.nextLine();
    				PiantaScelta.setNomeComune(nuovoNomeComune);
    				break;
    			//NOME SCENTIFICO
    			case "NS":
    				System.out.print("\nNUOVO NOME SCENTIFICO: ");
    				String nuovoNomeScentifico = scan.nextLine();
    				PiantaScelta.setNomeScentifico(nuovoNomeScentifico);
    				break;
    			//FAMIGLIA	
    			case "FA":
    				Famiglia nuovaFamiglia = new Famiglia();
    				boolean continuaFamiglia = true;
    				while(continuaFamiglia) {
    					System.out.println("\nMODIFICA FAMIGLIA - PIANTA ID: " + PiantaScelta.getIdPianta());
        				System.out.println("Cosa vuoi fare?");
        				System.out.println(" - modificare le caratteristiche della famiglia -> digita M");
        				System.out.println(" - cambiare la famiglia -> digita C");
        				System.out.println("Uscire da modifica famiglia della pianta con id " + PiantaScelta.getIdPianta() + " -> digita BACK");
        				System.out.print(" SCELTA: ");
        				String sceltaFamiglia = scan.nextLine().toUpperCase();
        				
        				switch(sceltaFamiglia) {
        					//MODIFICA FAMIGLIA
        					case "M":
        						nuovaFamiglia = modificaFamiglia(PiantaScelta.getFamiglia());
        						PiantaScelta.setFamiglia(nuovaFamiglia);
        						break;
        					//ASSEGNA UN'ALTRA FAMIGLIA
        					case "C":
        						
        						System.out.println("\nCosa vuoi fare?");
        						System.out.println(" - Scegliere una famiglia già esistente dall'elenco -> digita E");
        				    	System.out.println(" - Crea una nuova famiglia da assegnare alla pianta -> digita N");
        				    		
        				    	boolean continuaAssegna = true;
        				    	while(continuaAssegna) {
        				    		System.out.print(" SCELTA: ");
        				    		String sceltaAssegna = scan.nextLine().toUpperCase();
        				    		
        				    		switch(sceltaAssegna) {  			
        				    			case "N":		//CREA FAMIGLIA (e poi assegnala alla pianta)
        				    				nuovaFamiglia = creaFamiglia();
        				    				continuaAssegna = false;
        				    				break;
        				    			case "E":		//SCEGLI FAMIGLIA
        				    				String nome = " "; //serve per far capire a scegli famiglia che devo selezionarla dall'elenco			
        				    				//controllo se l'elenco delle famiglie è vuoto, nel caso in cui lo sia gli faccio creare una famiglia
        				    				if(famiglie.isEmpty()) {
        				    					System.out.println("\nNon c'è nessuna famiglia salvata nell'elenco");
        				    					nuovaFamiglia = creaFamiglia();   					
        				    				}else {
        				    					nuovaFamiglia = scegliFamiglia(nome);
        				    				}
        				    				continuaAssegna = false;
        				    				break;
        				    			default:
        				    				System.out.println("\nCiò che hai inserito non è un opzione valida!");
        				    		}
        				    	}
        						break;
        						
        					case "BACK":
			    				System.out.println("\nSei uscito da modifica famiglia della pianta con id " + PiantaScelta.getIdPianta());
        						continuaFamiglia = false;
        						break;
        					default:
                				System.out.println("Ciò che hai inserito non è un opzione valida.");
        					}
        				}
    				
    					PiantaScelta.setFamiglia(nuovaFamiglia);
    				break;
    			//SPECIE (genere)
    			case "OR":
    				System.out.print("\nNUOVO ORDINE: ");
    				String nuovaSpecie = scan.nextLine();
    				PiantaScelta.setSpecie(nuovaSpecie);
    				break;
    			//PREZZO
    			case "PR":
    				System.out.print("\nNUOVO PREZZO: ");
    		    	Double nuovoPrezzo = 0.0;
    				
    		    	boolean valido = true;
    		    	while (valido) {
    		    	    try {
    		    	    	nuovoPrezzo = Double.parseDouble(scan.nextLine());

    		    	        if (nuovoPrezzo >= 0.01) {
    		    	            valido = false;
    		    	        } else {
    		    	            System.out.println("\nInserisci un prezzo valido (>= 0.01).");
    		    	        }

    		    	    } catch (NumberFormatException e) {
    		    	        System.out.println("\nCiò che hai inserito non è un numero!");
    		    	    }
    		    	}
    		    	
    				PiantaScelta.setPrezzo(nuovoPrezzo);
    				break;
    			//GRANDEZZA
    			case "GR":
    				Grandezza nuovaGrandezza = null;
    				
    				System.out.println("\nNUOVA GRANDEZZA: ");
    				System.out.println(" - PICCOLA -> digita S");
    		    	System.out.println(" - MEDIA -> digita M");
    		    	System.out.println(" - GRANDE -> digita L");
    		    	
    		    	boolean valida = true;
    		    	while (valida) {
    		    		System.out.print(" SCELTA: ");
    		    	    String sceltaG = scan.nextLine().toUpperCase();

    		    	    switch (sceltaG) {
    		    	        case "S":
    		    	        	nuovaGrandezza = Grandezza.PICCOLA;
    		    	            valida = false;
    		    	            break;
    		    	        case "M":
    		    	        	nuovaGrandezza = Grandezza.MEDIA;
    		    	            valida = false;
    		    	            break;
    		    	        case "L":
    		    	        	nuovaGrandezza = Grandezza.GRANDE;
    		    	            valida = false;
    		    	            break;
    		    	        default:
    		    	            System.out.println("\n ciò che hai inserito non è un opzione valida.");
    		    	    }
    		    	}
    		    	
    		    	
    				PiantaScelta.setGrandezza(nuovaGrandezza);
    				break;
    			//POSIZIONE
    			case "PO":
    				System.out.print("\nNUOVA POSIZIONE: ");   

    				//RECUPERO LA NUOVA POSIZIONE
    		    	int idNuovoScaffale = scegliScaffale();	//scelgo lo scaffale
    		    	int idNuovoGradino = scegliGradino(idNuovoScaffale);	//scelgo il gradino
    		    	int idNuovaPosizione = scegliPosizione(idNuovoScaffale, idNuovoGradino);	//scelgo la posizione sul gradino    		    	
    		    	//Salvo in una stringa la nuova posizione
    		    	String nuovaPosizione = Integer.toString(idNuovoScaffale + 1) + "," + Integer.toString(idNuovoGradino + 1) + "," + Integer.toString(idNuovaPosizione + 1);
    		    	  	
    		    	//RECUPERO LA VECCHIA POSIZIONE
    		    	String[] parti = PiantaScelta.getPosizione().split(",");
    		    	int vecchioScaffale = Integer.parseInt(parti[0]);
    		    	int vecchioGradino = Integer.parseInt(parti[1]);
    		    	int vecchiaPosizione = Integer.parseInt(parti[2]);
    		    	
    		    	//RIMUOVO LA PIANTA DALLA SUA VECCHIA POSIZIONE -> faccio in modo che la vecchia posizione negli scaffali torni null
    		    	scaffali[vecchioScaffale -1].getGradini()[vecchioGradino-1].getPiantePerGradino()[vecchiaPosizione -1] = null;
    		      		    	
    		    	//CAMBIO L'ATTRIBUTO POSIZIONE DELLA PIANTA
    		    	PiantaScelta.setPosizione(nuovaPosizione);
    		    	
    		    	//INSEIRSCO LA PIANTA NELLA SUA NUOVA POSIZIONE
    		    	scaffali[idNuovoScaffale].getGradini()[idNuovoGradino].getPiantePerGradino()[idNuovaPosizione] = PiantaScelta;
    				
    				break;    				
    			//BACK
    			case "BACK":
    				//inserisco la pianta scelta nell'array della sua posizione //<- da fare
    				continua = false;
	    			System.out.println("\nSei uscito da modifica piante.");
    				break;
    			default:
	    			System.out.println("\nCiò che hai inserito non è un opzione valida.");
    				
    		}

    	}
    	
    	
    	
    }
    
    //RIMUOVI PIANTA
    public void rimuoviPianta() {
    	System.out.println("\nRIMUOVI PIANTA: ");
    	
    	//faccio scegliere la pianta da rimuvere
    	String caratt = "R"; //per indicare che il richiamo della funzione scegliPianta() viene da rimuoviPianta()
    	Pianta PiantaScelta = scegliPianta(caratt); //faccio scegliere la pianta da rimuovere
    	
    	//rimuovo la pianta dall'arrayList totPiante -> per ogni pianta (pianta ->) in totPiante, se l'id della pianta (pianta.getIdPianta()) è uguale all'id della pianta scelta (PiantaScelta.getIdPianta()) allora rimuovila dell'arrayList totPiante (totPiante.removeIf)
    	totPiante.removeIf(pianta -> pianta.getIdPianta() == PiantaScelta.getIdPianta());
    	
    	//rimuovo la pianta dalla sua posizione negli scaffali
    	
    	//recupero la posizione
    	String[] parti = PiantaScelta.getPosizione().split(",");
    	int idScaffale = Integer.parseInt(parti[0]);
    	int idGradino = Integer.parseInt(parti[1]);
    	int idPosizione = Integer.parseInt(parti[2]);
    	
    	//RIMUOVO LA PIANTA DALLA SUA NUOVA POSIZIONE -> faccio in modo che la vecchia posizione negli scaffali torni null
    	scaffali[idScaffale -1].getGradini()[idGradino-1].getPiantePerGradino()[idPosizione -1] = null;
    	   	
    	//messaggio di conferma
    	System.out.println("\nHai definitivamente rimosso la pianta " + PiantaScelta.getNomeScentifico() + " - id: " + PiantaScelta.getIdPianta());
    	
    	
    }
        
    //VISUALIZZA PIANTE
    public void visualizzaPiante() {
    	boolean continua = true; 	
    	while(continua) {
	    	System.out.println("\nVISUALIZZA PIANTE: ");
	    	System.out.println("\nCome vuoi visualizzare le piante? ");
	    	System.out.println(" - In ordine dalla prima inserita all'ultima inserita -> digita P");
	    	System.out.println(" - In ordine dall'ultima inserita alla prima inserita -> digita U");
	    	System.out.println(" - In ordine dalla più economica alla più costosa -> digita C");
	    	System.out.println(" - Solo le piante con un range di prezzo tra i 10€ e i 15€  -> digita E");
	    	System.out.println("Uscire da visualizza piante -> digita back");
	    	System.out.print(" SCELTA: ");
	    	String scelta = scan.nextLine().toUpperCase();
	    	
	    	int n=0;
	    	switch(scelta) {
	    		case "P":
	    			System.out.println("\nELENCO PIANTE - dalla prima inserita all'ultima: ");
	    			System.out.println("");
	    			
	    			//riordino le piante in base all'id: dal più basso al più alto
	    			totPiante.sort(Comparator.comparingDouble(Pianta::getIdPianta));
	    			
	    			//mostro le piante
	    			for(Pianta pianta: totPiante) {
	    				n++;
	    				visualizzaSingolaPianta(n, pianta);
	    	    	}
	    			break;
	    		case "U":
	    			System.out.println("\nELENCO PIANTE - dall'ultima inserita alla prima: ");
	    			System.out.println("");
	    			
	    			//riordino le piante in base all'id: dal più alto al più basso
	    			totPiante.sort(Comparator.comparingDouble(Pianta::getIdPianta).reversed());
	    			
	    			//mostro le piante
	    			for(Pianta pianta: totPiante) {
	    				n++;
	    				visualizzaSingolaPianta(n, pianta);
	    	    	}
	    			break;
	    		case "C":
	    			System.out.println("\nELENCO PIANTE - dalla più economica alla più costosa: ");
	    			System.out.println("");
	    			
	    			//riordino le piante in base al prezzo: dal più basso al più alto
	    			totPiante.sort(Comparator.comparingDouble(Pianta::getPrezzo));
	    			
	    			for(Pianta pianta: totPiante) {
	    				n++;
	    				visualizzaSingolaPianta(n, pianta);
	    	    	}
	    			break;
	    		case "E":
	    			System.out.println("\nELENCO PIANTE ECONOMICHE - range prezzo 10€-15€ ");
	    			System.out.println("");
	    			
	    			//riordino le piante in base al prezzo: dal più basso al più alto
	    			totPiante.sort(Comparator.comparingDouble(Pianta::getPrezzo));
	    			
	    			for(Pianta pianta: totPiante) {
	    				if(pianta.getPrezzo() >= 10 &&  pianta.getPrezzo() <= 15) {
	    					n++;
		    				visualizzaSingolaPianta(n, pianta);
	    				}
	    	    	}
	    			
	    			break;
	    		case "BACK":
	    			//per riportare l'elenco totPiante con l'ordine giusto riordino le piante in base all'id: dal più basso al più alto
	    			totPiante.sort(Comparator.comparingDouble(Pianta::getIdPianta));
	    			continua = false;
	    			System.out.println("\nSei uscito da visualizza piante.");
	    			break;
	    		default:
	    			System.out.println("\nCiò che hai inserito non è un opzione valida.");	    			
	    	}
    	}   	
    }
    
    //RICERCA PIANTA
    public void ricercaPianta() {
    	boolean continua = true;
    	
    	while(continua) {
    		int n = 0;
    		System.out.println("\nRICERCA PIANTE:");
    		
    		System.out.println("\nDigita l'id, il nome comune, il nome scentifico, la famiglia, l'ordine, la grandezza (S, M, L), il prezzo (scritto sempre con due decimali) o la posizione (scaffale,gradino,posizione) della pianta per cercarla nell'elenco.");
    		System.out.println("Inserisci solo una delle carateristiche, verranno fuori tutte le piante con quella caratteristica.");
    		System.out.println("Digita BACK se vuoi uscire da ricerca piante.");
    		System.out.print(" CERCA: ");    		
    		String ricerca = scan.nextLine();
    		System.out.println("");
    		
    		//trasformo la ricerca in un double nel caso in cui venga inserito il prezzo
    		int prezzo = -2;
    		try {
    			double prezzoDouble = Double.parseDouble(ricerca);
    			prezzo = (int) Math.floor(prezzoDouble);
    		} catch (NumberFormatException e) {
    			prezzo = -2; // valore di fallback
    		}
    		
    		if(ricerca.equalsIgnoreCase("back")) {
    			continua = false;
        		System.out.println("\nSei uscito da ricerca piante");
    		}else {
    			boolean ciSonoPiante = false;
    			
    			for(Pianta pianta: totPiante) { 
    				//treasformo il valore della grandezza in una stringa 
    				String grandezza = "";
    				if(pianta.getGrandezza().name().equalsIgnoreCase("PICCOLA")) {
    					grandezza = "S";
    		    	}else if(pianta.getGrandezza().name().equalsIgnoreCase("MEDIA")) {
    		    		grandezza = "M";
    		    	}else if(pianta.getGrandezza().name().equalsIgnoreCase("GRANDE")) {
    		    		grandezza = "L";
    		    	}
    				
    				//controllo se una della piante ha la carratteristicha che corrisponde a quella inserita
    				if(String.valueOf(pianta.getIdPianta()).equalsIgnoreCase(ricerca) || pianta.getNomeComune().equalsIgnoreCase(ricerca) || pianta.getNomeScentifico().equalsIgnoreCase(ricerca) || pianta.getFamiglia().getNome().equalsIgnoreCase(ricerca) || pianta.getSpecie().equalsIgnoreCase(ricerca) || (int) Math.floor(pianta.getPrezzo()) == prezzo || grandezza.equalsIgnoreCase(ricerca) || pianta.getGrandezza().name().equalsIgnoreCase(ricerca) || pianta.getPosizione().equalsIgnoreCase(ricerca)){
    					n++; //aumento n
    					visualizzaSingolaPianta(n,pianta); //mostro la pianta
    					ciSonoPiante = true; //dico che ci sono piante
    				}
				}
    			
    			if(ciSonoPiante == false) {
					System.out.println("Non sono stati trovati risultati per la tua ricerca");
				}
    		}


		}
    }

    //VISUALIZZA DETTAGLI PIANTA	-> NEW
    public void visualizzaSingolaPianta(int n, Pianta pianta) {
    	
    	String dimensione = "";
    	
    	if(pianta.getGrandezza().name().equalsIgnoreCase("PICCOLA")) {
    		dimensione = "S";
    	}else if(pianta.getGrandezza().name().equalsIgnoreCase("MEDIA")) {
    		dimensione = "M";
    	}else if(pianta.getGrandezza().name().equalsIgnoreCase("GRANDE")) {
    		dimensione = "L";
    	}
    	
    	System.out.println(n + ") ID: " + pianta.getIdPianta() + " - " + pianta.getNomeComune() + ", " + pianta.getNomeScentifico() + ", " + pianta.getFamiglia().getNome() + ", " + pianta.getSpecie() + " - dimensione: " + dimensione + " - posizione: " + pianta.getPosizione() +  " - prezzo: " + pianta.getPrezzo() + "€");
    }
    
    //SCEGLI PIANTA		-> NEW
    public Pianta scegliPianta(String caratt) {
    	int n=0;
    	Pianta piantaScelta = new Pianta();
    	
    	//mostro l'elenco di piante
    	System.out.println("\nElenco piante: ");
    	for(Pianta pianta: totPiante) {
    		n++;
    		System.out.println(n + ") ID: " + pianta.getIdPianta() + " - NOME SCENTIFICO: " + pianta.getNomeScentifico() + " - POSIZIONE: " + pianta.getPosizione());
    	}
    	
    	//caratteristica che cambia nella frase
    	if(caratt.equals("M")){
    		caratt="modificare";
    	}else if (caratt.equals("R")){
    		caratt="eliminare";
    	}
    	System.out.println("\nDigita il numero corrispondente all'id della pianta che vuoi " + caratt + ".");
    	
    	//faccio inserire l'id della pianta che si vuole scegliere
    	
    	int idPiantaScelta = 0;
    	boolean valido = true;
    	while (valido) {
    		System.out.print(" SCELTA: ");
    	    try {
    	    	idPiantaScelta = Integer.parseInt(scan.nextLine());

    	        if (idPiantaScelta >= 1) {
    	            valido = false;
    	        } else {
    	            System.out.println("\nInserisci un id valido");
    	        }

    	    } catch (NumberFormatException e) {
    	        System.out.println("\nCiò che hai inserito non è un numero!");
    	    }
    	}

    	//trovo la pianta con l'id corrispondente a quello inserito dall'utente
    	for(Pianta pianta: totPiante) {
    		if(pianta.getIdPianta()==idPiantaScelta) {
    	    	piantaScelta = pianta;    			
    		}
    	}
    	
    	//ritorno la pianta scelta 
    	return piantaScelta;
    }
    
    
    
    // ===== GESTIONE FAMIGLIE =====
    
    //CREA FAMIGLIA   
  	public Famiglia creaFamiglia() {
  		System.out.println("\nCREA FAMIGLIA");
  		
  		//dati che mi servono per la creazione di una famiglia
  		String nome;
  		String descrizione;
  		Famiglia famiglia;
  		
  		//variabile che indica se l'utente vuole continuare a creare una famiglia o sceglierla nel caso abbia inserito un nome di una famiglia già esistente
  		boolean continua = true;
  		
  		//NOME FAMIGLIA
  		boolean esiste;
  		do {
  			esiste = false;
  			System.out.print("\nNOME FAMIGLIA: ");
	    	nome = scan.nextLine();

	    	//controllo se il nome della famiglia esiste già nell'elenco
  		    for (Famiglia f : famiglie) {
  		        if (f.getNome().equalsIgnoreCase(nome)) {
  		        	System.out.println("\nQuesta famiglia esiste già nell'elenco.");
  		        	
  		        	//faccio scegliere all'utente se vuole continuare a creare una famiglia inserendo un altro nome oppure andare su scegli famiglia 
  		        	System.out.println("Vuoi inserire il nome di un altra famiglia (digita N) o vuoi selezionare questa famiglia dall'elenco (digita E)?"); 		
  		        	
  		        	//continuo il ciclo fino a quando non mi da un opzione valida
  		        	boolean continuaScelta = true;
  		        	while(continuaScelta) {
  		        		System.out.print(" SCELTA: ");
  		        		String scelta = scan.nextLine().toUpperCase();
  		        		switch(scelta) {
  		        			case "N":	        				
  		        				esiste = true; //nel caso vuole continuare a creare -> fa ripartire il ciclo per inserire un nome per la famiglia
  		        				continuaScelta = false; //l'opzione è valida, esco dal ciclo
  		        				break;
  		        			case "E":
  		        				// esiste rimane false quindi non riparte il ciclo per inserire un nome per la famiglia
  		        				continua = false; // nell'if sucessivo a quato ciclo, continua sarà false, e quindi faccio partire la funzione scegli famiglia 
  		        				continuaScelta = false; //l'opzione è valida, esco dal ciclo
  		        				break;
  		        			default:
  		        				System.out.println("\nCiò che hai inserito non è un opzione valida.");
  		        		}       	
  		        	}
  		        	
  		            break; //mi fa uscire dal ciclo foreach
  		        }
  		    }
  		} while (esiste);

    	
  		if(continua) {
	    	//DESCRIZIONE FAMIGLIA
	    	System.out.print("\nDESCRIZIONE: ");
	    	descrizione = scan.nextLine();
	    	
	    	//crezaione della famiglia
	    	famiglia = new Famiglia(nome,descrizione);
	    	
	    	//aggiungo la famiglia all'interno dell'arraylist delle famiglie
	    	famiglie.add(famiglia);
	    	
	    	System.out.println("\nHai aggiunto correttamente la famiglia " + famiglia.getNome() + " all'elenco delle famiglie.");
	    	
  		}else {
  			//faccio partire la funzione scegliFamiglia, passandogli il nome inserito dall'utente, così verrà direttamente scelta la famiglia con quel nome 
  			famiglia = scegliFamiglia(nome);
  		}
		    	
		return famiglia;   	
  	}
  	
  	//SCEGLI FAMIGLIA
  	public Famiglia scegliFamiglia(String nome) {
  		
  		Famiglia famiglia = new Famiglia();
  		
  		//se il nome è uguale ad uno spazio vuoto faccio selezionare dall'elenco, altrimenti assegno la famiglia con dato nome (già controllato se esiste in crea famiglia)
  		if(nome.equalsIgnoreCase(" ")){
  			System.out.println("\nSCEGLI FAMIGLIA");
			System.out.println("");
			
  			//mostro l'elenco di famiglie 
  			visualizzaFamiglie();
  			
  			//faccio scegliere la famiglia dall'elenco
  			System.out.println("\nInserisci il nome della famiglia che vuoi selezionare.");
  			
  			boolean trovata = true;
  			while(trovata) {	//il ciclo continua finche l'utente non inserisce un opzione valida
  				System.out.print(" NOME: ");
  	  			String nomeInserito = scan.nextLine();
  	  			
  	  			for(Famiglia f : famiglie) {
  	  				if(f.getNome().equalsIgnoreCase(nomeInserito)) {
  	  					//la famiglia da assegnare alla pianta diventa uguale alla famiglia trovata
  	  					famiglia=f;
  	  					trovata = false;	//esco dal ciclo
  	  					break;
  	  				}
  	  			}
  	  			
  	  			//messaggio che avvisa che la famiglia non è stata trovata
  	  			if(trovata) {
  	  				System.out.println("\nCiò che hai inserito non è un opzine valida.");
  	  			}	  			
  			}			
  		}else {
  			//ritorno la famiglia che corrisponde a quella con il nome che mi è stato passato 
  			for (Famiglia f : famiglie) {
  		        if (f.getNome().equalsIgnoreCase(nome)) {
  		            famiglia = f;
  		            break;
  		        }
  		    }
  		}
  		
  		
  		return famiglia;
  	}
  	
  	//VISUALIZZA ELENCO FAMIGLIE
  	public void visualizzaFamiglie() {
  		int n = 0;				
		//mostro l'elenco di famiglie
		for (Famiglia f : famiglie) {
			n++;
	  		System.out.println(n + ") " + f.getNome().toUpperCase() + " - " + f.getDescrizione());
	    }
  	}
  	
  	//MODIFICA FAMIGLIA
  	public Famiglia modificaFamiglia(Famiglia famigliaScelta) {
		System.out.println("\nMODIFICA DATI della FAMIGLIA " + famigliaScelta.getNome() + ":");

  		boolean continua=true;
  		while(continua) {
  			System.out.println("\nCosa vuoi modificare?");
  			System.out.println(" - NOME -> digita N -> " + famigliaScelta.getNome());
  			System.out.println(" - DESCRIZIONE -> digita D -> " + famigliaScelta.getDescrizione() );
  			System.out.println("Uscire da modifica dati famiglia -> digita BACK");
  			System.out.print(" SCELTA: ");
  			String scelta = scan.nextLine().toUpperCase();
  			
  			switch(scelta) {
  			 	case "N":
  		  			System.out.print("\nNUOVO NUOME FAMIGLIA: ");		
  		  			String nuovoNome = scan.nextLine();
  		  			famigliaScelta.setNome(nuovoNome);
  			 		break;
  			 	case "D":
  			 		System.out.print("\nNUOVA DESCRIZIONE FAMIGLIA: ");		
  		  			String nuovaDescrizione = scan.nextLine();
  		  			famigliaScelta.setDescrizione(nuovaDescrizione);
  			 		break;
  			 	case "BACK":
  		  			System.out.println("\nSei uscito da modifica dati famiglia.");
  			 		continua = false;
  			 		break;
  			 	default:
  		  			System.out.println("\nCiò che hai inserito non è un opzione valida.");

  			 		
  			}
  		}
  		
  		return famigliaScelta;
  	}
  	
  	
  	
  	// ==== GESTIONE SCAFFALI ====
  	
  	//VISUALIZZA SCAFFALI
  	public void mostraScaffali() {
  		for (int i = 0; i < scaffali.length; i++) {
  			System.out.println((i+1) + ") Scaffale " + (i+1) + (scaffali[i].isPieno()  ? " - PIENO" : ""));
  		}
  	}
  	
  	//SCEGLI SCAFFALE
  	public Integer scegliScaffale() {
  		
  		System.out.println("\nA quale scaffale vuoi aggiugere la nuova pianta? (digita il numero dello scaffale)");
  		
  		//mostro gli scaffali e 
  		mostraScaffali();
  		
  		//recupero il numero massimo di scaffali
  		int nMaxScaffali = scaffali[0].getnMaxScaffali();
  		
  		int idScaffaleScelto = 0;
  		
  		boolean valido = true;  		
  		while (valido) {
    	    try {
	            System.out.print("\nNUMERO SCAFFALE: ");
    	    	idScaffaleScelto = Integer.parseInt(scan.nextLine()) -1;

    	        if (idScaffaleScelto <nMaxScaffali && idScaffaleScelto >=0) {
    	        	if(scaffali[idScaffaleScelto].isPieno()) {
    	        		System.out.println("\nLo scaffale numero " + (idScaffaleScelto+1) + "è pieno, scegli un altro scaffale");
    	        	}else {
    	        		System.out.println("\nHai scelto lo scaffale numero " + (idScaffaleScelto+1));
        	            valido = false;
    	        	}    	        	
    	        } else {
    	            System.out.println("\nInserisci un numero valido (1<n<5).");
    	        }

    	    } catch (NumberFormatException e) {
    	        System.out.println("\nCiò che hai inserito non è un numero!");
    	    }
    	}
  		  		 	
  		return idScaffaleScelto;
  	}
  	
  	//VISUALIZZA GRADINI
  	public int mostraGradini(int scaffaleScelto) {
  		Gradino gradino = new Gradino();
  		int nMaxGradini = gradino.getnMaxGradini();
  		Gradino[] gradini = new Gradino[nMaxGradini];
  		
  		//recupero tutti i gradini dello scaffale
  		gradini = scaffali[scaffaleScelto].getGradini();
  		
  		//mostro i gradini
  		for (int i = 0; i < gradini.length; i++) {
  			System.out.println((i+1) + ") Gradino " + (i+1) + (gradini[i].isPieno()  ? " - PIENO" : ""));
  		}
  		
  		return nMaxGradini;
  	}
  	  	
  	//SCEGLI GRADINO
  	public Integer scegliGradino(int scaffaleScelto) {
  		
  		System.out.println("\nA quale gradino dello scaffale " + (scaffaleScelto+1) + " vuoi aggiugere la nuova pianta? (digita il numero del gradino)");
  		
  		//mostro i gradini e recupero il numero massimo di gradini
  		int nMaxGradini = mostraGradini(scaffaleScelto);
  		
  		int idGradinoScelto = 0;
  			
  		//faccio scegliere il gradino
  		boolean valido = true;  		
  		while (valido) {
    	    try {
	            System.out.print("\nNUMERO GRADINO: ");
	            idGradinoScelto = Integer.parseInt(scan.nextLine()) -1;

    	        if (idGradinoScelto <nMaxGradini && idGradinoScelto >=0) {
    	        	if(scaffali[scaffaleScelto].getGradini()[idGradinoScelto].isPieno()) {
    	        		System.out.println("\nIl gradino numero " + (idGradinoScelto+1) + "è pieno, scegli un altro gradino");
    	        	}else {
    	        		System.out.println("\nHai scelto il gradino numero " + (idGradinoScelto+1));
        	            valido = false;
    	        	}  
    	        } else {
    	            System.out.println("\nInserisci un numero valido (1<n<5).");
    	        }

    	    } catch (NumberFormatException e) {
    	        System.out.println("\nCiò che hai inserito non è un numero!");
    	    }
    	}
  		  		 	
  		return idGradinoScelto;
  	}
  	
  	//VISUALIZZA POSIZIONI
  	public int mostraPosizioni(int idScaffaleScelto, int idGradinoScelto) {
  		Gradino gradino = new Gradino();
  		int nMaxGradini = gradino.getnMaxGradini();
  		Gradino[] gradini = new Gradino[nMaxGradini];
  		int nMaxPiantePerGradino = gradino.getnMaxPiantePerGradino();
  		
  		//recupero tutti i gradini dello scaffale
  		gradini = scaffali[idScaffaleScelto].getGradini();
  		//recupero il gradino che mi serve
  		gradino = gradini[idGradinoScelto];
  		//recupero l'array delle piante
  		Pianta[] posizioniPiante = new Pianta[nMaxPiantePerGradino];
  		
  		//mostro le posizioni
  		for(int i = 0; i<posizioniPiante.length; i++) {
  			System.out.println((i+1)  + ") Posizione " + (i+1) + ((posizioniPiante[i] != null)  ? " - POSIZIONE OCCUPATA" : ""));
  		}
  		
  		return nMaxPiantePerGradino; 
  	}
  	
  	//SCEGLI POSIZIONE
  	public int scegliPosizione(int idScaffaleScelto, int idGradinoScelto) {
  		
  		//chiedo in quale posizione vuole inserire la pianta
  		System.out.println("\nIn quale posizione del gradino " + (idGradinoScelto+1) + " dello scaffale " + (idScaffaleScelto+1) + " vuoi inserire la nuova pianta? (digita il numero della posizione)");
  		
  		//mostro le posizioni e recupero il numero massimo di posizioni per un gradino
  		int nMaxPosizioni = mostraPosizioni(idScaffaleScelto,idGradinoScelto);
  		
  		
  		//qui
  		int idPosizioneScelta = 0;
  			
  		//faccio scegliere la posizione
  		boolean valido = true;  		
  		while (valido) {
    	    try {
	            System.out.print("\nNUMERO POSIZIONE: ");
	            idPosizioneScelta = Integer.parseInt(scan.nextLine()) -1;

    	        if (idPosizioneScelta <nMaxPosizioni && idPosizioneScelta >=0) {
    	        	if(scaffali[idScaffaleScelto].getGradini()[idGradinoScelto].getPiantePerGradino()[idPosizioneScelta] != null) {
    	        		System.out.println("\nLa posizione numero " + (idPosizioneScelta+1) + " è occupata, scegli un altra posizione");
    	        	}else {
    	        		System.out.println("\nHai scelto la posizione numero " + (idPosizioneScelta+1));
        	            valido = false;
    	        	}  
    	        } else {
    	            System.out.println("\nInserisci un numero valido (1<n<5).");
    	        }

    	    } catch (NumberFormatException e) {
    	        System.out.println("\nCiò che hai inserito non è un numero!");
    	    }
    	}
  		
  		return idPosizioneScelta;
  	}
  	
  	//CONTROLLO SE GLI SCAFFALI SONO PIENI
  	public void controllaPieno() {
  		//per ogni scaffale controllo se è pieno 
  		for(int i = 0; i < scaffaleFinto.getnMaxScaffali(); i++) {
  			scaffali[i].scaffaleAGradini();
  		}
  	}
  	
    
}