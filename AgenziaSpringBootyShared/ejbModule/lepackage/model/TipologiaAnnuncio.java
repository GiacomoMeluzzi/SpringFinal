package lepackage.model;

import java.util.Objects;

public class TipologiaAnnuncio {
	
	private Integer id;
	private String nome;
	
	public TipologiaAnnuncio() {}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof TipologiaAnnuncio))
			return false;
		TipologiaAnnuncio other = (TipologiaAnnuncio) obj;
		return Objects.equals(id, other.id);
	}
}
