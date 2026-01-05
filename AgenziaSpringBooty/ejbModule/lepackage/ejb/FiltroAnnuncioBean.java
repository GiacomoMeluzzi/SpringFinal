package lepackage.ejb;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.persistence.PersistenceException;

import lepackage.dao.AnnuncioDao;
import lepackage.error.AdvertNotFoundException;
import lepackage.error.FilterException;
import lepackage.error.FilterNotBuiltException;
import lepackage.model.Annuncio;
import lepackage.model.FiltroAnnuncioDTO;

@Stateless
@LocalBean
public class FiltroAnnuncioBean implements FiltroAnnuncioBeanLocal {
	
	@EJB
	private AnnuncioDao dao;

    public FiltroAnnuncioBean() {
    }

	@Override
	public FiltroAnnuncioDTO getFiltro(FiltroAnnuncioDTO filtro) throws FilterNotBuiltException {
		return filtro;
	}

	@Override
	public List<Annuncio> selectbyfilter(FiltroAnnuncioDTO filtro) throws PersistenceException, AdvertNotFoundException, FilterException {
		return dao.selectbyfilter(filtro);
	}

}
