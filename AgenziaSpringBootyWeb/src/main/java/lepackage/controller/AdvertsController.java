package lepackage.controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.EJBTransactionRolledbackException;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lepackage.ejb.AnnuncioEJBLocal;
import lepackage.ejb.DomandaEJBLocal;
import lepackage.ejb.UtenteEJBLocal;
import lepackage.error.AdvertException;
import lepackage.error.AdvertNotFoundException;
import lepackage.error.DomandaException;
import lepackage.error.DomandaNotFoundException;
import lepackage.error.GenericClassError;
import lepackage.error.UserNotFoundException;
import lepackage.error.UserSuperException;
import lepackage.model.Annuncio;
import lepackage.model.Citta;
import lepackage.model.Domanda;
import lepackage.model.TipologiaImmobile;
import lepackage.model.Utente;

@Controller
@RequestMapping(value = "ad")
public class AdvertsController {

	@Autowired
	private AnnuncioEJBLocal ejb;
	@Autowired
	private UtenteEJBLocal utenteEjb;
	@Autowired
	private DomandaEJBLocal domandaEjb;

	@RequestMapping(value = "viewadverts", method = RequestMethod.GET)
	public String findalladverts(Model model) {
		try {
			List<Annuncio> annunci = ejb.selectalljoin();
			model.addAttribute("annunci", annunci);
			if (model.containsAttribute("edit")) {
				model.addAttribute("operation", "edit");
			}
			if (model.containsAttribute("delete")) {
				model.addAttribute("operation", "delete");
			}
		} catch (EJBTransactionRolledbackException e) {
			model.addAttribute("errorcode", 499);
			return "error";
		} catch (AdvertNotFoundException e) {
			return error(e, model);
		}
		return "advtable";
	}

	@RequestMapping(value = "requestnewadvert", method = RequestMethod.GET)
	public String requestnewadvert(Model model) {
		try {
			setAttributes(model);
		} catch (UserNotFoundException | GenericClassError e) {
			return error(e, model);
		}
		return "advinsert";
	}

	@RequestMapping(value = "newadvert", method = RequestMethod.POST)
	public String newannuncio(@RequestParam("data_string") String dataString, Annuncio annuncio, Model model)
			throws ParseException {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
			annuncio.setData_pubblicazione(sdf.parse(dataString));
		} catch (ParseException e) {
			Date defaultData = new Date();
			annuncio.setData_pubblicazione(defaultData);
		}
		if (annuncio.getSpese_aggiuntive() != null && annuncio.getSpese_aggiuntive().isEmpty()) {
			annuncio.setSpese_aggiuntive(null);
		}
		try {
			try {
				ejb.newannuncio(annuncio);
			} catch (EJBTransactionRolledbackException e) {
				model.addAttribute("errorcode", 499);
				return "error";
			}
		} catch (AdvertException e) {
			return error(e, model);
		}
		model.addAttribute("done", "yes");
		return "redirect:/ad/viewadverts";
	}

	@RequestMapping(value = "editannunciorequest", method = RequestMethod.GET)
	private String adeditrequest(Integer id, Model model) {
		try {
			Annuncio annuncio = ejb.selectbyid(id);
			setAttributes(model);
			model.addAttribute("annuncio", annuncio);
			model.addAttribute("operation", "edit");
		} catch (AdvertNotFoundException e) {
			return error(e, model);
		} catch (UserNotFoundException | GenericClassError e) {
			return error(e, model);
		}
		return "advedit";
	}

	@RequestMapping(value = "doadvedit", method = RequestMethod.POST)
	private String doadvedit(@RequestParam("data_string") String dataString, Annuncio annuncio, Model model,
			RedirectAttributes redirect) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
			annuncio.setData_pubblicazione(sdf.parse(dataString));
			if (annuncio.getSpese_aggiuntive() != null && annuncio.getSpese_aggiuntive().isEmpty()) {
				annuncio.setSpese_aggiuntive(null);
			}
			ejb.update(annuncio);
			model.addAttribute("annuncio", annuncio);
			redirect.addFlashAttribute("edit", "edit");
		} catch (AdvertException e) {
			return error(e, model);
		} catch (ParseException e) {
			return "error";
		}
		return "redirect:/ad/viewadverts";
	}

	@RequestMapping(value = "deleteannunciorequest", method = RequestMethod.GET)
	private String addeleterequest(Integer id, Model model) {
		try {
			Annuncio annuncio = ejb.selectbyid(id);
			model.addAttribute("annuncio", annuncio);
			model.addAttribute("operation", "delete");
		} catch (AdvertNotFoundException e) {
			return error(e, model);
		}
		return "advedit";
	}

	@RequestMapping(value = "doadvdelete", method = RequestMethod.POST)
	public String doadvdelete(Integer id, Model model, RedirectAttributes redirect) {
		try {
			ejb.delete(id);
			redirect.addFlashAttribute("delete", "delete");
		} catch (AdvertException e) {
			return error(e, model);
		}
		return "redirect:/ad/viewadverts";
	}

	// domande

	@RequestMapping(value = "goask", method = RequestMethod.GET)
	public String goAsk(Integer annuncio_id, Integer utente_id, Model model) {
		model.addAttribute("annuncio_id", annuncio_id);
		model.addAttribute("utente_id", utente_id);
		return "askpage";
	}

	@RequestMapping(value = "doask", method = RequestMethod.POST)
	public String doAsk(String data_string, Domanda domanda, Model model) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
			domanda.setData_domanda(sdf.parse(data_string));
			domandaEjb.insert(domanda);
		} catch (DomandaException e) {
			return error(e, model);
		} catch (ParseException e) {
			Date defaultData = new Date();
			domanda.setData_domanda(defaultData);
		}
		return "redirect:/ad/viewadverts";
	}

	@RequestMapping(value = "goguestquestions", method = RequestMethod.GET)
	public String goGuestAsk(Model model, HttpSession session, RedirectAttributes redirect) {
		try {
			Integer userId = (Integer) session.getAttribute("idutente");
			List<Domanda> domande = new ArrayList<Domanda>();
			domande = domandaEjb.selectbyrichiedenteid(userId);
			model.addAttribute("domande", domande);
			if (redirect.containsAttribute("deleted")) {
				model.addAttribute("deleted", "yes");
			}
		} catch (DomandaNotFoundException e) {
			return error(e, model);
		} catch (NullPointerException e) {
			return "error";
		}
		return "domandetable";
	}

	@RequestMapping(value = "goquestions", method = RequestMethod.GET)
	public String goUserAsk(Model model, HttpSession session, RedirectAttributes redirect) {

		try {
			String user = (String) session.getAttribute("user");
			List<Domanda> domande = new ArrayList<Domanda>();
			if (user.equals("user")) {
				Integer id = (Integer) session.getAttribute("idutente");
				domande = domandaEjb.selectbyutenteid(id);
			}
			if (user.equals("admin")) {
				domande = domandaEjb.selectalljoin();
			}
			if (redirect.containsAttribute("deleted")) {
				model.addAttribute("deleted", "yes");
			}
			model.addAttribute("domande", domande);
			
		} catch (NullPointerException e) {
			return "error";
		} catch (DomandaNotFoundException e) {
			return error(e, model);
		}
		return "domandetable";
	}
	
	@RequestMapping(value = "requestanswer", method = RequestMethod.GET)
	public String requestAnswer(@RequestParam("operation") String operation,
			Integer id, Model model, HttpSession session) {
		try {
			Domanda domanda = domandaEjb.selectbyid(id);
			model.addAttribute("domanda", domanda);
			model.addAttribute("operation", operation);
		} catch (DomandaNotFoundException e) {
			return error(e, model);
		}		
		return "rispondi";
	}
	
	@RequestMapping(value = "doanswer", method = RequestMethod.POST)
	public String doAnswerQuestion(@RequestParam("risposta_string") String risposta_string, 
			Integer id, Model model) {
		try {
			Domanda domanda = domandaEjb.selectbyid(id);
			domanda.setRisposta(risposta_string);
			domandaEjb.update(domanda);
			model.addAttribute("domanda", domanda);
		} catch (DomandaNotFoundException e) {
			return error(e, model);
		}		
		return "redirect:/ad/goquestions";
	}
	
	@RequestMapping(value = "dodeletequestion", method = RequestMethod.POST)
	public String doDeleteQuestion(Integer id, Model model, HttpSession session, RedirectAttributes redirect) {
		try {
			domandaEjb.delete(id);
			String user = (String) session.getAttribute("user");
			redirect.addFlashAttribute("deleted", "yes");
			if (user.equals("guest")) {
				return "redirect:/ad/goguestquestions";
			}
		} catch (DomandaNotFoundException e) {
			return error(e, model);
		} catch(NullPointerException e) {
			return "error";
		}
 		return "redirect:/ad/goquestions";
	}

	// metodi privati
	private String error(UserSuperException e, Model model) {
		model.addAttribute("errorcode", e.getErrorcode());
		return "error";
	}

	private void setAttributes(Model model) throws UserNotFoundException, GenericClassError {
		try {
			List<Utente> utenti = new ArrayList<Utente>();
			try {
				utenti = utenteEjb.findByNotId(1);
			} catch (UserNotFoundException e) {
				throw new UserNotFoundException();
			}
			List<Citta> citta = new ArrayList<Citta>();
			List<TipologiaImmobile> immobili = ejb.selectalltipoimmobile();
			citta = ejb.selectallcitta();
			model.addAttribute("citta", citta);
			model.addAttribute("immobili", immobili);
			model.addAttribute("utenti", utenti);
		} catch (GenericClassError e) {
			throw new GenericClassError();
		}
	}
}
