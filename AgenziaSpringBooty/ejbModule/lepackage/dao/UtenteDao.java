package lepackage.dao;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJBTransactionRolledbackException;
import javax.ejb.Stateless;
import javax.persistence.PersistenceException;

import org.apache.ibatis.session.SqlSession;

import lepackage.error.DeleteException;
import lepackage.error.InsertException;
import lepackage.error.UpdateException;
import lepackage.error.UserNotFoundException;
import lepackage.mapper.UtenteMapper;
import lepackage.model.Utente;
import lepackage.utils.MyBatisUtils;

@Stateless
public class UtenteDao {
	
	public Utente find(String email) throws UserNotFoundException, PersistenceException {
		Utente ret = null;
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();//apro la connessione
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);//ottengo un riferimento al mapper (interfaccia)
	    ret = theMapper.find(email);
	    session.commit();
	    session.close();	    
	    return ret;		
	}
	
	public Utente findById(Integer id) throws UserNotFoundException, PersistenceException {
		Utente ret = null;
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    ret = theMapper.findById(id);
	    session.commit();
	    session.close();	    
	    return ret;		
	}
	
	public List<Utente> findByNotId(Integer id) throws UserNotFoundException, PersistenceException {
		List<Utente> list = new ArrayList<Utente>();
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    list = theMapper.findByNotId(id);
	    session.commit();
	    session.close();	    
	    return list;		
	}
	
	public Utente findUtente(Utente utente) throws UserNotFoundException, PersistenceException  {
		Utente ret = null;
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    ret = theMapper.findUtente(utente);
	    session.commit();
	    session.close();	    
	    return ret;		
	}
	
	public List<Utente> findAllJoin() throws UserNotFoundException, PersistenceException {
		List<Utente> list = new ArrayList<Utente>();
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    list = theMapper.findAllJoin();
	    session.commit();
	    session.close();	    
	    return list;		
	}
	
	public List<Utente> findAll() throws UserNotFoundException, PersistenceException {
		List<Utente> list = new ArrayList<Utente>();
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    list = theMapper.findAll();
	    session.commit();
	    session.close();	    
	    return list;		
	}

	public void insert(Utente utente) throws InsertException, PersistenceException  {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    theMapper.insert(utente);
	    session.commit();
	    session.close();
	}
	
	public void updateUtente(Utente utente) throws EJBTransactionRolledbackException, UpdateException, PersistenceException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    theMapper.updateUtente(utente);
	    session.commit();
	    session.close();
	}
	
	public void updatePsw(Utente utente) throws UpdateException, PersistenceException  {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    theMapper.updatePsw(utente);
	    session.commit();
	    session.close();
	}
	
	public void deleteUtente(Integer id) throws DeleteException, PersistenceException{
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	    theMapper.deleteUtente(id);
	    session.commit();
	    session.close();
	}
	
}
