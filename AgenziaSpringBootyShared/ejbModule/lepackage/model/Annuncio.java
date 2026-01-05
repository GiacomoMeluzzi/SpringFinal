package lepackage.model;

import java.util.Date;
import java.util.Objects;

public class Annuncio {

    private Integer id;
    private Date data_pubblicazione;
    private Date data_rimozione;
    //per join
    private Integer citta_id;
    private Citta citta;
    //per join
    private Integer utente_id;
    private Utente utente;
    //per join
    private Integer tipologia_immobile_id;
    private TipologiaImmobile tipologia_immobile;
    //per join
    private Integer tipologia_annuncio_id;
    private TipologiaAnnuncio tipologia_annuncio;
	private String titolo;
    private String descrizione;
    private String spese_aggiuntive;
    private Integer prezzo;
    private String zona;
    private Short mq;
    private Short numero_stanze;
    private Short piano;
    private Short esiste_ascensore;
    private Short esiste_garage;
    private Short esiste_posto_auto_assegnato;
    private Short esiste_terrazzo;
    private Integer numero_visualizzazioni;
    
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Date getData_pubblicazione() {
		return data_pubblicazione;
	}
	public void setData_pubblicazione(Date data_pubblicazione) {
		this.data_pubblicazione = data_pubblicazione;
	}
	public Date getData_rimozione() {
		return data_rimozione;
	}
	public void setData_rimozione(Date data_rimozione) {
		this.data_rimozione = data_rimozione;
	}
	public Integer getCitta_id() {
		return citta_id;
	}
	public void setCitta_id(Integer citta_id) {
		this.citta_id = citta_id;
	}
	public Integer getUtente_id() {
		return utente_id;
	}
	public void setUtente_id(Integer utente_id) {
		this.utente_id = utente_id;
	}
	public Integer getTipologia_immobile_id() {
		return tipologia_immobile_id;
	}
	public void setTipologia_immobile_id(Integer tipologia_immobile_id) {
		this.tipologia_immobile_id = tipologia_immobile_id;
	}
	public String getTitolo() {
		return titolo;
	}
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	public String getSpese_aggiuntive() {
		return spese_aggiuntive;
	}
	public void setSpese_aggiuntive(String spese_aggiuntive) {
		this.spese_aggiuntive = spese_aggiuntive;
	}
	public Integer getPrezzo() {
		return prezzo;
	}
	public void setPrezzo(Integer prezzo) {
		this.prezzo = prezzo;
	}
	public String getZona() {
		return zona;
	}
	public void setZona(String zona) {
		this.zona = zona;
	}
	public Short getMq() {
		return mq;
	}
	public void setMq(Short mq) {
		this.mq = mq;
	}
	public Short getNumero_stanze() {
		return numero_stanze;
	}
	public void setNumero_stanze(Short numero_stanze) {
		this.numero_stanze = numero_stanze;
	}
	public Short getPiano() {
		return piano;
	}
	public void setPiano(Short piano) {
		this.piano = piano;
	}
	public Short getEsiste_ascensore() {
		return esiste_ascensore;
	}
	public void setEsiste_ascensore(Short esiste_ascensore) {
		this.esiste_ascensore = esiste_ascensore;
	}
	public Short getEsiste_garage() {
		return esiste_garage;
	}
	public void setEsiste_garage(Short esiste_garage) {
		this.esiste_garage = esiste_garage;
	}
	public Short getEsiste_posto_auto_assegnato() {
		return esiste_posto_auto_assegnato;
	}
	public void setEsiste_posto_auto_assegnato(Short esiste_posto_auto_assegnato) {
		this.esiste_posto_auto_assegnato = esiste_posto_auto_assegnato;
	}
	public Short getEsiste_terrazzo() {
		return esiste_terrazzo;
	}
	public void setEsiste_terrazzo(Short esiste_terrazzo) {
		this.esiste_terrazzo = esiste_terrazzo;
	}
	public Integer getNumero_visualizzazioni() {
		return numero_visualizzazioni;
	}
	public void setNumero_visualizzazioni(Integer numero_visualizzazioni) {
		this.numero_visualizzazioni = numero_visualizzazioni;
	}
	public Utente getUtente() {
		return utente;
	}
	public void setUtente(Utente utente) {
		this.utente = utente;
	}
	public TipologiaImmobile getTipologia_immobile() {
		return tipologia_immobile;
	}
	public void setTipologia_immobile(TipologiaImmobile tipologia_immobile) {
		this.tipologia_immobile = tipologia_immobile;
	}
	public Citta getCitta() {
		return citta;
	}
	public void setCitta(Citta citta) {
		this.citta = citta;
	}    	
	
	public Integer getTipologia_annuncio_id() {
		return tipologia_annuncio_id;
	}
	public void setTipologia_annuncio_id(Integer tipologia_annuncio_id) {
		this.tipologia_annuncio_id = tipologia_annuncio_id;
	}
	public TipologiaAnnuncio getTipologia_annuncio() {
		return tipologia_annuncio;
	}
	public void setTipologia_annuncio(TipologiaAnnuncio tipologia_annuncio) {
		this.tipologia_annuncio = tipologia_annuncio;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Annuncio))
			return false;
		Annuncio other = (Annuncio) obj;
		return Objects.equals(id, other.id);
	}
    
}
