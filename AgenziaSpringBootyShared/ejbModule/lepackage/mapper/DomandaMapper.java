package lepackage.mapper;

import java.util.List;

import lepackage.model.Domanda;

public interface DomandaMapper {
	
	public List<Domanda> selectall();
	
	public List<Domanda> selectalljoin();
	
	public Domanda selectbyid(Integer id);
	
	public List<Domanda> selectbyutenteid(Integer id);
	
	public List<Domanda> selectbyrichiedenteid(Integer id);
	
	public void insert(Domanda domanda);
	
	public void update(Domanda domanda);
	
	public void delete(Integer id);
}
