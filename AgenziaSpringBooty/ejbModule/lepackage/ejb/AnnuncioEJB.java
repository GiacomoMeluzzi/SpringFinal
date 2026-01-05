package lepackage.ejb;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.persistence.PersistenceException;
import lepackage.dao.AnnuncioDao;
import lepackage.error.AdvertException;
import lepackage.error.AdvertNotFoundException;
import lepackage.error.GenericClassError;
import lepackage.model.Annuncio;
import lepackage.model.Citta;
import lepackage.model.TipologiaImmobile;

@Stateless
@LocalBean
public class AnnuncioEJB implements AnnuncioEJBLocal {

	@EJB
	private AnnuncioDao dao;
	
    public AnnuncioEJB() {
    }
    
    public List<Annuncio> selectall() throws PersistenceException, AdvertNotFoundException {
    	return dao.selectall();
    }
    
    public List<Annuncio> selectalljoin() throws PersistenceException, AdvertNotFoundException {
    	return dao.selectalljoin();
    }

	@Override
	public Annuncio selectbyid(Integer id) throws PersistenceException, AdvertNotFoundException {
		return dao.select(id);
	}

	@Override
	public void update(Annuncio annuncio) throws PersistenceException, AdvertException {
		dao.update(annuncio);
		}

	@Override
	public void delete(Integer id) throws PersistenceException, AdvertException {
		dao.delete(id);
	}

	@Override
	public void newannuncio(Annuncio annuncio) throws PersistenceException, AdvertException
	{
		dao.newannuncio(annuncio);
	}

	//metodi città
	@Override
	public List<Citta> selectallcitta() throws PersistenceException, GenericClassError {
		return dao.selectallcitta();
	}
	
	//metodi tipologia_immobile
	@Override
	public List<TipologiaImmobile> selectalltipoimmobile() throws PersistenceException, GenericClassError {
		return dao.selectalltipoimmobile();
	}

}
