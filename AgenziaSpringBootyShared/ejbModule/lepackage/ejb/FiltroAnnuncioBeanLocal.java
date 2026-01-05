package lepackage.ejb;

import java.util.List;

import javax.ejb.Local;
import javax.persistence.PersistenceException;

import lepackage.error.AdvertNotFoundException;
import lepackage.error.FilterException;
import lepackage.error.FilterNotBuiltException;
import lepackage.model.Annuncio;
import lepackage.model.FiltroAnnuncioDTO;

@Local
public interface FiltroAnnuncioBeanLocal {
	
	public FiltroAnnuncioDTO getFiltro(FiltroAnnuncioDTO filtro) throws FilterNotBuiltException;
	
	public List<Annuncio> selectbyfilter(FiltroAnnuncioDTO filtro) throws 
		PersistenceException, FilterException, AdvertNotFoundException;
}
