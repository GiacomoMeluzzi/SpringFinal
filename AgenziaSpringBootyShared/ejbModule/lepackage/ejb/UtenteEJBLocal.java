package lepackage.ejb;

import java.util.List;

import javax.ejb.Local;
import javax.persistence.PersistenceException;

import lepackage.error.DeleteException;
import lepackage.error.InsertException;
import lepackage.error.UpdateException;
import lepackage.error.UserNotFoundException;
import lepackage.model.Utente;

@Local
public interface UtenteEJBLocal {
	
	public Utente find(String email) throws PersistenceException, UserNotFoundException;
	
	public Utente findById(Integer id) throws PersistenceException, UserNotFoundException;
	
	public Utente findUtente(Utente utente) throws PersistenceException, UserNotFoundException;
	
	List<Utente> findByNotId(Integer id) throws PersistenceException, UserNotFoundException;
	
	public List<Utente> findAll() throws PersistenceException, UserNotFoundException;
	
	public List<Utente> findAllJoin() throws PersistenceException, UserNotFoundException;

	public void insert(Utente utente) throws PersistenceException, InsertException;
	
	public void updateUtente(Utente utente) throws PersistenceException, UpdateException;
	
	public void updatePsw(Utente utente) throws PersistenceException, UpdateException;
	
	public void deleteUtente(Integer id) throws PersistenceException, DeleteException;
	
}
