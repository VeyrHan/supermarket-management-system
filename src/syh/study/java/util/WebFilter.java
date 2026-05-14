package syh.study.java.util;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class WebFilter implements Filter {
	private String charSet;
	public void destroy() {
	}

	public void doFilter(ServletRequest request, ServletResponse response,
			FilterChain chain) throws IOException, ServletException {
		request.setCharacterEncoding(this.charSet);
		chain.doFilter(request, response);//
	}

	public void init(FilterConfig filterConfig) throws ServletException {
		this.charSet=filterConfig.getInitParameter("charset");
	}
}
