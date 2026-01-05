package lepackage.dao;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.PersistenceException;

import org.apache.ibatis.session.SqlSession;

import lepackage.error.AdvertException;
import lepackage.error.AdvertNotFoundException;
import lepackage.error.FilterException;
import lepackage.error.GenericClassError;
import lepackage.mapper.AnnuncioMapper;
import lepackage.model.Annuncio;
import lepackage.model.Citta;
import lepackage.model.FiltroAnnuncioDTO;
import lepackage.model.TipologiaImmobile;
import lepackage.utils.MyBatisUtils;

@Stateless
public class AnnuncioDao {	
	
	public List<Annuncio> selectall() throws PersistenceException, AdvertNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		List<Annuncio> annunci = theMapper.selectall();
	    session.commit();
	    session.close();	    
	    return annunci;
	}
	
	public List<Annuncio> selectalljoin() throws PersistenceException, AdvertNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		List<Annuncio> annunci = theMapper.selectalljoin();
	    session.commit();
	    session.close();	    
	    return annunci;
	}
	
	public Annuncio select(Integer id) throws PersistenceException, AdvertNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		Annuncio annuncio = theMapper.selectbyid(id);
	    session.commit();
	    session.close();	    
	    return annuncio;
	}
	
	public void newannuncio(Annuncio annuncio) throws PersistenceException, AdvertException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		theMapper.newannuncio(annuncio);
	    session.commit();
	    session.close();	 
	}
	
	public void update(Annuncio annuncio) throws PersistenceException, AdvertException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		theMapper.updateannuncio(annuncio);
	    session.commit();
	    session.close();	 
	}
	
	public void delete(Integer id) throws PersistenceException, AdvertException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		theMapper.delete(id);
	    session.commit();
	    session.close();	 
	}
	
	//metodi città
	public List<Citta> selectallcitta() throws PersistenceException, GenericClassError {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		List<Citta> citta = theMapper.selectallcitta();
	    session.commit();
	    session.close();	    
	    return citta;
	}
	
	//metodi tipologia_immobile
	public List<TipologiaImmobile> selectalltipoimmobile() throws PersistenceException, GenericClassError {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		List<TipologiaImmobile> immobili = theMapper.selectalltipoimmobile();
	    session.commit();
	    session.close();	    
	    return immobili;
	}
	
	//metodi filtro
	public List<Annuncio> selectbyfilter(FiltroAnnuncioDTO filtro) throws PersistenceException, FilterException, AdvertNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
		List<Annuncio> annunci = theMapper.selectbyfilter(filtro);
	    session.commit();
	    session.close();	    
	    return annunci;
	}
}
