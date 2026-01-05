package lepackage.controller;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJBTransactionRolledbackException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import lepackage.ejb.UtenteEJBLocal;
import lepackage.error.DeleteException;
import lepackage.error.InsertException;
import lepackage.error.UpdateException;
import lepackage.error.UserNotFoundException;
import lepackage.error.UserSuperException;
import lepackage.model.Utente;

@Controller
@RequestMapping(value = "index")
public class UtenteController {

	@Autowired
	private UtenteEJBLocal ejb;

	@RequestMapping(value = "login", method = RequestMethod.GET)
	public String load(HttpSession session, Model model) {

		String authorized = session.getAttribute("authorized") != null ? (String) session.getAttribute("authorized")
				: "";
		session.removeAttribute("authorized");
		model.addAttribute("authorized", authorized);
		return "index";
	}

	@RequestMapping(value = "login", method = RequestMethod.POST)
	public String login(Utente utente, HttpSession session, HttpServletResponse response, Model model) {
		Utente u = null;

		try {
			u = ejb.findUtente(utente);
		} catch (EJBTransactionRolledbackException e) {
			model.addAttribute("errorcode", 101);
			return "error";
		}		
		catch (UserNotFoundException e) {
			return error(e, model);

		} 
		if (u == null) {
			model.addAttribute("authorized", "mistake");
			return "index";
		}

		String user = "user";
		Cookie cookie = new Cookie("access", "yes");
		cookie.setMaxAge(300);

		if (u.getRuolo_id().equals(1)) {
			user = "admin";
			Cookie cookie1 = new Cookie("admin", "yes");
			cookie1.setMaxAge(300);
			response.addCookie(cookie1);
		}
		if (u.getRuolo_id().equals(3)) {
			user = "guest";
		}
		Integer uId = u.getId();
		response.addCookie(cookie);
		session.setAttribute("username", u.getUsername().toUpperCase());
		session.setAttribute("idutente", uId);
		session.setAttribute("user", user);
		return "benvenuto";
	}

	@RequestMapping(value = "insert", method = RequestMethod.GET)
	public String goWelcome() {
		return "insert";
	}

	@RequestMapping(value = "insert", method = RequestMethod.POST)
	public String insert(Utente utente, String operation, Model model, HttpServletResponse response,
			HttpSession session) {
		try {
			ejb.insert(utente);

		} catch (InsertException e) {			return error(e, model);

		} 

		if (operation != null && operation.equals("subscribe")) {
			model.addAttribute("operation", operation);
			String user = "guest";
			Cookie cookie = new Cookie("access", "yes");
			cookie.setMaxAge(60);
			model.addAttribute("username", utente.getUsername().toUpperCase());
			response.addCookie(cookie);
			session.setAttribute("user", user);
			return "benvenuto";
		}
		return "redirect:/index/table";
	}

	@RequestMapping(value = "table", method = RequestMethod.GET)
	public String findAll(HttpSession session, Model model) {
		List<Utente> list;
		try {
			list = ejb.findAllJoin();
			session.setAttribute("utenti", list);

		} catch (UserNotFoundException e) {
			return error(e, model);
		} 
		return "table";
	}

	@RequestMapping(value = "editrequest", method = RequestMethod.GET)
	public String editrequest(Integer id, Model model) {
		Utente utente;
		try {
			utente = ejb.findById(id);
			model.addAttribute("operation", "update");
			model.addAttribute("utente", utente);
		} catch (UserNotFoundException e) {
			return error(e, model);
		} 
		return "edit";
	}

	@RequestMapping(value = "doedit", method = RequestMethod.POST)
	public String edit(Utente utente, Model model) {
		try {
			ejb.updateUtente(utente);
		} catch (UpdateException e) {
			return error(e, model);
		} 
		return "redirect:/index/table";
	}

	@RequestMapping(value = "deleterequest", method = RequestMethod.GET)
	public String deleterequest(Integer id, Model model) {
		Utente utente;
		try {
			utente = ejb.findById(id);
			model.addAttribute("operation", "delete");
			model.addAttribute("utente", utente);
		} catch (UserNotFoundException e) {
			return error(e, model);
		} 
		return "edit";
	}

	@RequestMapping(value = "dodelete", method = RequestMethod.POST)
	public String delete(Utente utente, Model model) {

		try {
			ejb.deleteUtente(utente.getId());
		} catch (DeleteException e) {
			return error(e, model);
		} 
		return "redirect:/index/table";
	}

	@RequestMapping(value = "requestPswEdit", method = RequestMethod.GET)
	public String editPsw(@RequestParam("id") Integer id, Model model, HttpSession session) {

		Utente utente;
		try {
			utente = ejb.findById(id);
		} catch (UserNotFoundException e) {
			return error(e, model);
		} 
		model.addAttribute("operation", "password");
		session.setAttribute("utente", utente);

		return "edit";
	}

	@RequestMapping(value = "doPswEdit", method = RequestMethod.POST)
	public String doEditPsw(@RequestParam("nuovapassword") String nuovapassword, HttpSession session, Model model) {

		Utente utente = (Utente) session.getAttribute("utente");
		utente.setPassword(nuovapassword);
		try {
			ejb.updatePsw(utente);
		} catch (UpdateException e) {
			return error(e, model);
		}
		model.addAttribute("username", utente.getNome());
		model.addAttribute("operation", "password");
		session.removeAttribute("utente");
		model.addAttribute("errorcode", 1);
		session.removeAttribute("utente");
		return "benvenuto";
	}
	
	@RequestMapping(value="showone", method = RequestMethod.GET)
	public String findone(@RequestParam("id") Integer id, Model model) {
		try {
			List<Utente> utenti = new ArrayList<Utente>();
			Utente utente  = ejb.findById(id);
			utenti.add(utente);
			model.addAttribute("utenti", utenti);
			model.addAttribute("goback", "adverts");
		} catch (UserNotFoundException e) {
			return error(e, model);
		}
		return "table";
	}

	private String error(UserSuperException e, Model model) {
		model.addAttribute("errorcode", e.getErrorcode());
		return "error";
	}

}
