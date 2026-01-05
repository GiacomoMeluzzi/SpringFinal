package lepackage.ejb;

import java.util.List;

import javax.ejb.Local;
import javax.persistence.PersistenceException;

import lepackage.error.DomandaException;
import lepackage.error.DomandaNotFoundException;
import lepackage.model.Domanda;

@Local
public interface DomandaEJBLocal {
	
	public List<Domanda> selectall() throws PersistenceException, DomandaNotFoundException;
	
	public List<Domanda> selectalljoin() throws PersistenceException, DomandaNotFoundException;
	
	public Domanda selectbyid(Integer id) throws  PersistenceException, DomandaNotFoundException;
	
	public List<Domanda> selectbyutenteid(Integer id) throws  PersistenceException, DomandaNotFoundException;
	
	public List<Domanda> selectbyrichiedenteid(Integer id) throws  PersistenceException, DomandaNotFoundException;
	
	public void update(Domanda domanda) throws PersistenceException, DomandaNotFoundException;
	
	public void insert(Domanda domanda) throws PersistenceException, DomandaException;
	
	public void delete(Integer id) throws PersistenceException, DomandaNotFoundException;
}
