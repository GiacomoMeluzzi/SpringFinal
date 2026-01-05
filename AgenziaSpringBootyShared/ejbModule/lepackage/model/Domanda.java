package lepackage.model;

import java.util.Date;
import java.util.Objects;

public class Domanda {

    private Integer id;
    private Date data_domanda;
    private String domanda;
    private String risposta;
    //per join
    private Integer annuncio_id;
    private Annuncio annuncio;
    //per join
    private Integer utente_id;
    private Utente utente;
    //per join
    private Integer richiedente_id;
    private Utente richiedente;
    
    public Domanda() {}
    
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Date getData_domanda() {
		return data_domanda;
	}
	public void setData_domanda(Date data_domanda) {
		this.data_domanda = data_domanda;
	}
	public String getDomanda() {
		return domanda;
	}
	public void setDomanda(String domanda) {
		this.domanda = domanda;
	}
	public String getRisposta() {
		return risposta;
	}
	public void setRisposta(String risposta) {
		this.risposta = risposta;
	}
	public Integer getAnnuncio_id() {
		return annuncio_id;
	}
	public void setAnnuncio_id(Integer annuncio_id) {
		this.annuncio_id = annuncio_id;
	}
	public Integer getUtente_id() {
		return utente_id;
	}
	public void setUtente_id(Integer utente_id) {
		this.utente_id = utente_id;
	}	
	
	public Integer getRichiedente_id() {
		return richiedente_id;
	}

	public void setRichiedente_id(Integer richiedente_id) {
		this.richiedente_id = richiedente_id;
	}

	public Annuncio getAnnuncio() {
		return annuncio;
	}

	public void setAnnuncio(Annuncio annuncio) {
		this.annuncio = annuncio;
	}

	public Utente getUtente() {
		return utente;
	}

	public void setUtente(Utente utente) {
		this.utente = utente;
	}

	public Utente getRichiedente() {
		return richiedente;
	}

	public void setRichiedente(Utente richiedente) {
		this.richiedente = richiedente;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Domanda))
			return false;
		Domanda other = (Domanda) obj;
		return Objects.equals(id, other.id);
	}  
    
}