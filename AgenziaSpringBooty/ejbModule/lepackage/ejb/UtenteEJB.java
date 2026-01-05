package lepackage.ejb;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.persistence.PersistenceException;

import lepackage.dao.UtenteDao;
import lepackage.error.DeleteException;
import lepackage.error.InsertException;
import lepackage.error.UpdateException;
import lepackage.error.UserNotFoundException;
import lepackage.model.Utente;

@Stateless
@LocalBean
public class UtenteEJB implements UtenteEJBLocal {
	
	@EJB
	private UtenteDao dao;
	
    public UtenteEJB() {
    }

	@Override
	public Utente find(String email) throws PersistenceException, UserNotFoundException {
		return dao.find(email);
	}
	
	@Override
	public Utente findUtente(Utente utente) throws PersistenceException, UserNotFoundException {
		return dao.findUtente(utente);
	}

	@Override
	public List<Utente> findAll() throws PersistenceException, UserNotFoundException {
		return dao.findAll();
	}

	@Override
	public void insert(Utente utente) throws PersistenceException, InsertException {
		dao.insert(utente);
	}

	@Override
	public void updateUtente(Utente utente) throws PersistenceException, UpdateException {
		dao.updateUtente(utente);
	}

	@Override
	public Utente findById(Integer id) throws PersistenceException, UserNotFoundException {
		return dao.findById(id);
	}

	@Override
	public void deleteUtente(Integer id) throws PersistenceException, DeleteException {
		dao.deleteUtente(id);
	}

	@Override
	public List<Utente> findAllJoin() throws PersistenceException, UserNotFoundException {
		return dao.findAllJoin();
	}

	@Override
	public void updatePsw(Utente utente) throws PersistenceException, UpdateException {
		dao.updatePsw(utente);
	}

	@Override
	public List<Utente> findByNotId(Integer id) throws PersistenceException, UserNotFoundException {
		return dao.findByNotId(id);
	}


}
