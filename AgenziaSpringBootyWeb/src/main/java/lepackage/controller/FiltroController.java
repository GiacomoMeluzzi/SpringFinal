package lepackage.controller;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJBTransactionRolledbackException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lepackage.ejb.AnnuncioEJBLocal;
import lepackage.ejb.FiltroAnnuncioBeanLocal;
import lepackage.ejb.UtenteEJBLocal;
import lepackage.error.AdvertNotFoundException;
import lepackage.error.FilterException;
import lepackage.error.GenericClassError;
import lepackage.error.UserNotFoundException;
import lepackage.error.UserSuperException;
import lepackage.model.Annuncio;
import lepackage.model.Citta;
import lepackage.model.FiltroAnnuncioDTO;
import lepackage.model.TipologiaImmobile;
import lepackage.model.Utente;

@Controller
@RequestMapping(value = "filtro")
public class FiltroController {

	@Autowired
	private FiltroAnnuncioBeanLocal ejb;
	@Autowired
	private AnnuncioEJBLocal annuncioEjb;
	@Autowired
	private UtenteEJBLocal utenteEjb;

	@RequestMapping(value = "requestfilter", method = RequestMethod.GET)
	public String requestFilter(Model model) {
		try {
			setAttributes(model);
		} catch (UserNotFoundException | GenericClassError e) {
			return error(e, model);
		} catch (NullPointerException e) {
			return "error";
		}
		return "filter";
	}

	@RequestMapping(value = "dofilter", method = RequestMethod.POST)
	public String doFilter(FiltroAnnuncioDTO filtro, Model model, RedirectAttributes redirect) {
	    //probabilmente c'è un modo più elegante per fare questo
		if (filtro.getTipologia_annuncio_id() != null && filtro.getTipologia_annuncio_id() == 0) {
	        filtro.setTipologia_annuncio_id(null);
	    }
	    if (filtro.getTipologia_immobile_id() != null && filtro.getTipologia_immobile_id() == 0) {
	        filtro.setTipologia_immobile_id(null);
	    }
	    if (filtro.getCitta_id() != null && filtro.getCitta_id() == 0) {
	        filtro.setCitta_id(null);
	    }
	    if (filtro.getAscensore() != null && filtro.getAscensore() == 0) {
	        filtro.setAscensore(null);
	    }
	    if (filtro.getGarage() != null && filtro.getGarage() == 0) {
	        filtro.setGarage(null);
	    }
	    if (filtro.getTerrazzo() != null && filtro.getTerrazzo() == 0) {
	        filtro.setTerrazzo(null);
	    }
	    if (filtro.getPosto_auto() != null && filtro.getPosto_auto() == 0) {
	        filtro.setPosto_auto(null);
	    }
	    if (filtro.getNo_spese() != null && filtro.getNo_spese() == 0) {
	        filtro.setNo_spese(null);
	    }
	    if (filtro.getZona() != null && filtro.getZona().trim().isEmpty()) {
	        filtro.setZona(null);
	    }
	    if (filtro.getTitolo() != null && filtro.getTitolo().trim().isEmpty()) {
	        filtro.setTitolo(null);
	    }
		redirect.addFlashAttribute("filtro", filtro);
		return "redirect:/filtro/doquery";
	}

	@RequestMapping(value = "doquery", method = RequestMethod.GET)
	public String dofilterquery(Model model, ModelMap modelMap) throws EJBTransactionRolledbackException {
		try {
			FiltroAnnuncioDTO filtro = (FiltroAnnuncioDTO) modelMap.get("filtro");
			List<Annuncio> annunci = ejb.selectbyfilter(filtro);
			model.addAttribute("annunci", annunci);
			model.addAttribute("fromfiltro", "yes");
		} catch (FilterException | AdvertNotFoundException e) {
			return error(e, model);
		} catch (EJBTransactionRolledbackException e) {
			model.addAttribute("errorcode", 500);
			return "error";
		}
		return "advtable";
	}

	private String error(UserSuperException e, Model model) {
		model.addAttribute("errorcode", e.getErrorcode());
		return "error";
	}

	private void setAttributes(Model model) throws GenericClassError, UserNotFoundException {
		try {
			List<Utente> utenti = new ArrayList<Utente>();
			try {
				utenti = utenteEjb.findByNotId(1);
			} catch (UserNotFoundException e) {
				throw new UserNotFoundException();
			}
			List<Citta> citta = new ArrayList<Citta>();
			List<TipologiaImmobile> immobili = annuncioEjb.selectalltipoimmobile();
			citta = annuncioEjb.selectallcitta();
			model.addAttribute("citta", citta);
			model.addAttribute("immobili", immobili);
			model.addAttribute("utenti", utenti);
		} catch (GenericClassError e) {
			throw new GenericClassError();
		}
	}
}
