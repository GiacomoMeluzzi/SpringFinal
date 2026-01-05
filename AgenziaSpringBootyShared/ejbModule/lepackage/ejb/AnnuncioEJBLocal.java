package lepackage.ejb;

import java.util.List;

import javax.ejb.Local;
import javax.persistence.PersistenceException;

import lepackage.error.AdvertException;
import lepackage.error.AdvertNotFoundException;
import lepackage.error.GenericClassError;
import lepackage.model.Annuncio;
import lepackage.model.Citta;
import lepackage.model.TipologiaImmobile;

@Local
public interface AnnuncioEJBLocal {
	
	public List<Annuncio> selectall() throws PersistenceException, AdvertNotFoundException;
	
	public List<Annuncio> selectalljoin() throws PersistenceException, AdvertNotFoundException;

	public Annuncio selectbyid(Integer id) throws PersistenceException, AdvertNotFoundException;
	
	public void newannuncio (Annuncio annuncio) throws PersistenceException, AdvertException;
	
	public void update (Annuncio annuncio) throws PersistenceException, AdvertException;

	public void delete (Integer id) throws PersistenceException, AdvertException;
	
	//metodi città
	public List<Citta> selectallcitta() throws PersistenceException, GenericClassError;
	
	//mapper per tipologia_annuncio
	public List<TipologiaImmobile> selectalltipoimmobile()throws PersistenceException, GenericClassError;
}
