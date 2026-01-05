package lepackage.controller;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping(value = "info")
public class PageController {

	@RequestMapping(value = "benvenuto", method = RequestMethod.GET)
	public String back() {
		return "benvenuto";
	}

	@RequestMapping(value = "wantlogout", method = RequestMethod.GET)
	public String goLogout() {
		return "wantlogout";
	}

	@RequestMapping(value = "dologout", method = RequestMethod.POST)
	public String doLogout(HttpSession session, HttpServletRequest request, HttpServletResponse response) {
		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (int i = 0; i < cookies.length; i++) {
				if (cookies[i].getName().equals("access")) {
					cookies[i].setMaxAge(0);
					response.addCookie(cookies[i]);
				}
			}
		}
		session.removeAttribute("user");
		session.removeAttribute("idutente");
		session.removeAttribute("username");
		return "redirect:/index/login";
	}
	
}
