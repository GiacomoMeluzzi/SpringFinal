package lepackage.dao;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.PersistenceException;

import org.apache.ibatis.session.SqlSession;

import lepackage.error.DomandaException;
import lepackage.error.DomandaNotFoundException;
import lepackage.mapper.DomandaMapper;
import lepackage.model.Domanda;
import lepackage.utils.MyBatisUtils;

@Stateless
public class DomandaDao {
	
	public List<Domanda> selectall() throws PersistenceException, DomandaNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		List<Domanda> domande = theMapper.selectall();
	    session.commit();
	    session.close();	    
	    return domande;
	}
	
	public List<Domanda> selectalljoin() throws PersistenceException, DomandaNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		List<Domanda> domande = theMapper.selectalljoin();
	    session.commit();
	    session.close();	    
	    return domande;
	}
	
	public Domanda selectbyid(Integer id) throws PersistenceException, DomandaNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		Domanda domanda = theMapper.selectbyid(id);
	    session.commit();
	    session.close();	    
	    return domanda;
	}
	
	public List<Domanda> selectbyutenteid(Integer id) throws PersistenceException, DomandaNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		List<Domanda> domande = theMapper.selectbyutenteid(id);
	    session.commit();
	    session.close();	    
	    return domande;
	}
	
	public List<Domanda> selectbyrichiedenteid(Integer id) throws PersistenceException, DomandaNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		List<Domanda> domande = theMapper.selectbyrichiedenteid(id);
	    session.commit();
	    session.close();	    
	    return domande;
	}
	
	public void insert(Domanda domanda) throws PersistenceException, DomandaException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		theMapper.insert(domanda);
	    session.commit();
	    session.close();	    
	}
	
	public void update(Domanda domanda) throws PersistenceException, DomandaNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		theMapper.update(domanda);
	    session.commit();
	    session.close();	    
	}
	
	public void delete(Integer id) throws PersistenceException, DomandaNotFoundException {
		SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession();
		DomandaMapper theMapper = session.getMapper(DomandaMapper.class);
		theMapper.delete(id);
	    session.commit();
	    session.close();	    
	}
	
}
