package GESTIONE_FILE;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Scanner;

import PIANTA.Famiglia;
import PIANTA.Pianta;
import PIANTA.Pianta.Grandezza;

public class GestioneDatabase {
	
	//variabile per la connessione
	Connection conn=null;

	public GestioneDatabase() {		
	}

	//APRI CONNESSIONE
	public void apriConnessione() throws SQLException {
		conn=DriverManager.getConnection("jdbc:hsqldb:hsql://localhost/fiore", "SA", "");
	}
	
	//CHIUDI CONNESSIONE
	public void chiudiConnessione() {
		if (conn!=null)
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}
	
	//RECUPERO DATI dal DATABASE
	public Object[] recuperaDatiDB() {
		//ARRAY di OBJECT per passare i dati al main
		Object[] arrayPassaggio = new Object[2];
		
		//ARRAY LIST per mettere detro i dati dal database
		ArrayList<Pianta> totPiante = new ArrayList<>(); 	//0
		ArrayList<Famiglia> famiglie = new ArrayList<>(); 	//1
		
		//APRO CONNESSIONE e RECUPERO i DATI
		try {
			
			//APRO CONNESSIONE
			apriConnessione();
			
			// === FAMIGLIE ===
			
			//recupero la tabella famiglie dal database
			PreparedStatement connessioneFamiglie = conn.prepareStatement("select * from FAMIGLIE");
			//eseguo la query
			ResultSet contenitoreFamiglie = connessioneFamiglie.executeQuery();

			while (contenitoreFamiglie.next()) {
				//recupero i dati dalla tabella recuperata dal database
			    String nome = contenitoreFamiglie.getString(1);
				String descrizione = contenitoreFamiglie.getString(2);
				
				//creo la famiglia
				Famiglia contenitoreFamiglia = new Famiglia(nome, descrizione);
				//aggiungo la famiglia all'arraylist
				famiglie.add(contenitoreFamiglia);
			}
			
			//aggiungo l'arraylist delle famiglie all'array di passaggio			
			arrayPassaggio[1] = famiglie;
			
			// === PIANTE ===
			
			//recupero la tabella piante dal database
			PreparedStatement connessionePiante = conn.prepareStatement("select * from PIANTE");
			//eseguo la query
			ResultSet contenitorePiante = connessionePiante.executeQuery();

			while (contenitorePiante.next()) {
				//recupero i dati dalla tabella recuperata dal database
				int idPianta = contenitorePiante.getInt(1);
			    String nomeComune = contenitorePiante.getString(2);
				String nomeScentifico = contenitorePiante.getString(3);
				String nomeFamiglia = contenitorePiante.getString(4);
				Famiglia famiglia = null;
				for(Famiglia f: famiglie) {
					if(f.getNome().equalsIgnoreCase(nomeFamiglia)) {
						famiglia = f;
					}
				}
				String specie = contenitorePiante.getString(5);
			    double prezzo= contenitorePiante.getInt(6);
			    int tipoGrandezza = contenitorePiante.getInt(7);
			    Grandezza grandezza = null;
			    if(tipoGrandezza == 1) {
			    	grandezza = Grandezza.PICCOLA;
			    }else if(tipoGrandezza == 2) {
			    	grandezza = Grandezza.MEDIA;
			    }else if(tipoGrandezza == 3) {
			    	grandezza = Grandezza.GRANDE;
			    }
			    String posizione  = contenitorePiante.getString(8);
				
			    //creo la pianta
				Pianta contenitorePianta = new Pianta(idPianta, nomeComune, nomeScentifico,  famiglia, specie, prezzo, grandezza, posizione);	
				//aggiungo la pianta all'arraylis delle piante
				totPiante.add(contenitorePianta);
				
			}
			
			//aggiungo l'arraylist delle piante all'arraylist di passaggio
			arrayPassaggio[0] = totPiante;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
				
		//CHIUDO CONNESSIONE
		finally {
			//CHIUSURA CONNESSIONE -> FUNZIONE
			chiudiConnessione();
		}
		
		return arrayPassaggio;
		
	}
		
	//SALVO MODIFICHE sul DATABASE
	public void salvaModifiche(ArrayList<Pianta> piante, ArrayList<Famiglia> famiglie) {
		//APRO CONNESSIONE e RECUPERO i DATI
		try {
			
			//APRO CONNESSIONE
			apriConnessione();
			
			//SVUOTO IL DATABASE
			
			//piante
			PreparedStatement svuotaPiante = conn.prepareStatement("DELETE FROM PIANTE");
	        svuotaPiante.executeUpdate();
	        //famiglie
	        PreparedStatement svuotaFamiglie = conn.prepareStatement("DELETE FROM FAMIGLIE");
	        svuotaFamiglie.executeUpdate();
			
			//INSERISCO TUTTE le FAMIGLIE
	        String sqlFamiglia = "INSERT INTO FAMIGLIE (nome, descrizione) VALUES (?, ?)";
	        PreparedStatement psFam = conn.prepareStatement(sqlFamiglia);

	        for (Famiglia f : famiglie) {
	            psFam.setString(1, f.getNome());
	            psFam.setString(2, f.getDescrizione());
	            psFam.executeUpdate();
	        }
			
			//INSERISCO TUTTE le PIANTE
	        String sqlPianta = "INSERT INTO PIANTE (idPianta, nomeComune, nomeScientifico, famiglia, specie, prezzo, grandezza, posizione) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	        PreparedStatement psPianta = conn.prepareStatement(sqlPianta);

	        for (Pianta p : piante) {
	            psPianta.setInt(1, p.getIdPianta());
	            psPianta.setString(2, p.getNomeComune());
	            psPianta.setString(3, p.getNomeScentifico());
	            // Recupero il nome della famiglia dall'oggetto Famiglia contenuto nella pianta
	            psPianta.setString(4, p.getFamiglia().getNome()); 
	            psPianta.setString(5, p.getSpecie());
	            psPianta.setDouble(6, p.getPrezzo());
	            // Conversione Enum Grandezza -> INT
	            int gInt = 0;
	            if (p.getGrandezza() == Grandezza.PICCOLA) gInt = 1;
	            else if (p.getGrandezza() == Grandezza.MEDIA) gInt = 2;
	            else if (p.getGrandezza() == Grandezza.GRANDE) gInt = 3; 
	            psPianta.setInt(7, gInt);
	            psPianta.setString(8, p.getPosizione());
	            
	            
	            psPianta.executeUpdate();
	        }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return;
		}
				
		//CHIUDO CONNESSIONE
		finally {
			//CHIUSURA CONNESSIONE -> FUNZIONE
			chiudiConnessione();
		}
	}
	
}
