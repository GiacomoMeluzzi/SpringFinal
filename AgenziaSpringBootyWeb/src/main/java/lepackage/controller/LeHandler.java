package lepackage.controller;

import javax.ejb.EJBException;
import javax.ejb.EJBTransactionRolledbackException;
import org.apache.ibatis.exceptions.PersistenceException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class LeHandler {
	
	@ExceptionHandler(EJBTransactionRolledbackException.class)
	public String rolledback(EJBTransactionRolledbackException e, Model model) {
		model.addAttribute("errorcode", 500);		
		return "error";
	}
	
	@ExceptionHandler(EJBException.class)
    public String ejb(Model model) {
        model.addAttribute("errorcode", 501);
        return "error";
    }
	
	@ExceptionHandler(PersistenceException.class)
	public String persistence(PersistenceException e, Model model) {
		model.addAttribute("errorcode", 502);		
		return "error";
	}
	
}
