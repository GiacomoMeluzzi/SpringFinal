package lepackage.filter;

import java.io.IOException;
import java.util.HashMap;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LogFilter extends HttpFilter {

	private static final long serialVersionUID = 1945228707867218049L;

	public LogFilter() {
		super();
	}

	public void destroy() {
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HashMap<String, String> publicArea = new HashMap<String, String>();
		publicArea.put("/index/login", "index.jsp");
		publicArea.put("/info/nologin", "infoServlet");
		publicArea.put("/index/insert", "insert.jsp");
		publicArea.put("/error.jsp", "error");
		String uri = req.getRequestURI().substring(req.getContextPath().length());
		
		if (publicArea.containsKey(uri) || uri.endsWith(".css")) {
			chain.doFilter(request, response);
			return;
		}

		HttpSession session = req.getSession();
		Cookie[] cookies = req.getCookies();

		if (session.getAttribute("user") != null 
				&& (session.getAttribute("user").equals("admin") || session.getAttribute("user").equals("user")
						|| session.getAttribute("user").equals("guest"))) {
			chain.doFilter(request, response);
			return;
		}

		if (cookies != null) {
			for (Cookie cookie : cookies) {
				if (cookie.getName().equals("access") && cookie.getValue().equals("yes")) {
					chain.doFilter(request, response);
					return;
				}
			}
		}

		HttpServletResponse res = (HttpServletResponse) response;
		session.setAttribute("authorized", "no");
		res.sendRedirect(req.getContextPath() + "/index/login");
	}

	public void init(FilterConfig fConfig) throws ServletException {
	}

}
