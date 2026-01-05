package lepackage.mapper;

import java.util.List;

import lepackage.model.Annuncio;
import lepackage.model.Citta;
import lepackage.model.FiltroAnnuncioDTO;
import lepackage.model.TipologiaImmobile;

public interface AnnuncioMapper {
	
	public List<Annuncio> selectall();
	
	public List<Annuncio> selectalljoin();
	
	public Annuncio selectbyid(Integer id);
	
	public void newannuncio (Annuncio annuncio);
	
	public void updateannuncio (Annuncio annuncio);
	
	public void delete(Integer id);
	
	//mapper per città	
	public List<Citta> selectallcitta();
	
	//mapper per tipologia_annuncio
	public List<TipologiaImmobile> selectalltipoimmobile();
	
	//mapper filtro
	public List<Annuncio> selectbyfilter(FiltroAnnuncioDTO filtro);
}
