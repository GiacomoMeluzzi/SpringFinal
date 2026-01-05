package lepackage.mapper;

import java.util.List;

import lepackage.model.Utente;

public interface UtenteMapper {
	
	Utente find(String email);	
	
	Utente findById(Integer id);	
	
	List<Utente> findByNotId(Integer id);
	
	List<Utente> findAllJoin();
	
	Utente findUtente(Utente utente);
	
	List<Utente> findAll();
	
	void insert(Utente utente);
	
	void updateUtente(Utente utente);	
	
	void updatePsw(Utente utente);
	
	void deleteUtente(Integer id);
}
