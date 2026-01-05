package lepackage.model;

import java.util.Objects;

public class Utente {

	private Integer id;
	private String email;
	private String nome;
	private String cognome;
	private String username;
	private String password;
	private String telefono;
	private Integer ruolo_id;
	private String ruolo_nome;

	public Utente() {
	}

	public Utente(Integer id, String email, String nome, String cognome, String username, String password,
			String telefono, Integer ruolo_id) {
		super();
		this.id = id;
		this.email = email;
		this.nome = nome;
		this.cognome = cognome;
		this.username = username;
		this.password = password;
		this.telefono = telefono;
		this.ruolo_id = ruolo_id;
	}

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

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public Integer getRuolo_id() {
		return ruolo_id;
	}

	public void setRuolo_id(Integer ruolo_id) {
		this.ruolo_id = ruolo_id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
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
		if (!(obj instanceof Utente)) {
			return false;
		}
		Utente other = (Utente) obj;
		return Objects.equals(id, other.id);
	}

	public String getRuolo_nome() {
		return ruolo_nome;
	}

	public void setRuolo_nome(String ruolo_nome) {
		this.ruolo_nome = ruolo_nome;
	}

}
