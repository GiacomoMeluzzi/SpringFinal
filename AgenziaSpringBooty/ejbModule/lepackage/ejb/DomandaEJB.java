package lepackage.ejb;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.persistence.PersistenceException;

import lepackage.dao.DomandaDao;
import lepackage.error.DomandaException;
import lepackage.error.DomandaNotFoundException;
import lepackage.model.Domanda;

@Stateless
@LocalBean
public class DomandaEJB implements DomandaEJBLocal {
	
	@EJB
	private DomandaDao dao;
	
    public DomandaEJB() {
    }

	@Override
	public List<Domanda> selectall() throws PersistenceException, DomandaNotFoundException {
		return dao.selectall();
	}
	
	@Override
	public List<Domanda> selectalljoin() throws PersistenceException, DomandaNotFoundException {
		return dao.selectalljoin();
	}

	@Override
	public Domanda selectbyid(Integer id) throws PersistenceException, DomandaNotFoundException {
		return dao.selectbyid(id);
	}

	@Override
	public void update(Domanda domanda) throws PersistenceException, DomandaNotFoundException {
		dao.update(domanda);		
	}

	@Override
	public void delete(Integer id) throws PersistenceException, DomandaNotFoundException {
		dao.delete(id);		
	}

	@Override
	public List<Domanda> selectbyutenteid(Integer id) throws PersistenceException, DomandaNotFoundException {
		return dao.selectbyutenteid(id);
	}
	
	@Override
	public List<Domanda> selectbyrichiedenteid(Integer id) throws PersistenceException, DomandaNotFoundException {
		return dao.selectbyrichiedenteid(id);
	}

	@Override
	public void insert(Domanda domanda) throws PersistenceException, DomandaException {
		dao.insert(domanda);
	}

}
