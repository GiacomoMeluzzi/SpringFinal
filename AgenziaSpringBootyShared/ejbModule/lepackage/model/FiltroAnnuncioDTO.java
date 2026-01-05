package lepackage.model;

public class FiltroAnnuncioDTO {
	
	 	private Integer tipologia_annuncio_id;
	    private Integer tipologia_immobile_id;
	    private Integer prezzo_min;
	    private Integer prezzo_max;
	    private Integer mq_min;
	    private Integer stanze_min;
	    private Integer citta_id;
	    private Short ascensore;
	    private Short garage;
	    private Short terrazzo;
	    private Short posto_auto;
	    private String zona;
	    private Short no_spese;
	    private String titolo;
	    private String order; 	    
	    
	    public Integer getTipologia_annuncio_id() {
			return tipologia_annuncio_id;
		}

		public void setTipologia_annuncio_id(Integer tipologia_annuncio_id) {
			this.tipologia_annuncio_id = tipologia_annuncio_id;
		}

		public Integer getTipologia_immobile_id() {
			return tipologia_immobile_id;
		}

		public void setTipologia_immobile_id(Integer tipologia_immobile_id) {
			this.tipologia_immobile_id = tipologia_immobile_id;
		}

		public Integer getCitta_id() {
			return citta_id;
		}

		public void setCitta_id(Integer citta_id) {
			this.citta_id = citta_id;
		}

		public FiltroAnnuncioDTO() {}

		public Integer getPrezzo_min() {
			return prezzo_min;
		}

		public void setPrezzo_min(Integer prezzo_min) {
			this.prezzo_min = prezzo_min;
		}

		public Integer getPrezzo_max() {
			return prezzo_max;
		}

		public void setPrezzo_max(Integer prezzo_max) {
			this.prezzo_max = prezzo_max;
		}

		public Integer getMq_min() {
			return mq_min;
		}

		public void setMq_min(Integer mq_min) {
			this.mq_min = mq_min;
		}

		public Integer getStanze_min() {
			return stanze_min;
		}

		public void setStanze_min(Integer stanze_min) {
			this.stanze_min = stanze_min;
		}

		public Short getAscensore() {
			return ascensore;
		}

		public void setAscensore(Short ascensore) {
			this.ascensore = ascensore;
		}

		public Short getGarage() {
			return garage;
		}

		public void setGarage(Short garage) {
			this.garage = garage;
		}

		public Short getTerrazzo() {
			return terrazzo;
		}

		public void setTerrazzo(Short terrazzo) {
			this.terrazzo = terrazzo;
		}

		public Short getPosto_auto() {
			return posto_auto;
		}

		public void setPosto_auto(Short posto_auto) {
			this.posto_auto = posto_auto;
		}

		public String getZona() {
			return zona;
		}

		public void setZona(String zona) {
			this.zona = zona;
		}

		public Short getNo_spese() {
			return no_spese;
		}

		public void setNo_spese(Short no_spese) {
			this.no_spese = no_spese;
		}

		public String getTitolo() {
			return titolo;
		}

		public void setTitolo(String titolo) {
			this.titolo = titolo;
		}

		public String getOrder() {
			return order;
		}

		public void setOrder(String order) {
			this.order = order;
		}
	    

}
