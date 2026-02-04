package PIANTA;

import java.util.Scanner;
import java.util.ArrayList;

public class Famiglia {
	
	//attributi
	public String nome;
	public String descrizione;
	
	//costruttore vuoto 
	public Famiglia() {
		
	}
	
	//costruttore
	public Famiglia(String nome, String descrizione) {
		super();
		this.nome = nome;
		this.descrizione = descrizione;
	}

	//getter e setter
	public String getNome() {return nome;}
	public void setNome(String nome) {this.nome = nome;}
	public String getDescrizione() {return descrizione;}
	public void setDescrizione(String descrizione) {this.descrizione = descrizione;}
	
	
	
}
