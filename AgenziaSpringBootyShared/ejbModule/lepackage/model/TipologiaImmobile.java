package lepackage.model;

import java.util.Objects;

public class TipologiaImmobile {

	private Integer id;
	private String nome;
	
	public TipologiaImmobile() {}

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
		if (!(obj instanceof TipologiaImmobile))
			return false;
		TipologiaImmobile other = (TipologiaImmobile) obj;
		return Objects.equals(id, other.id);
	}
}
