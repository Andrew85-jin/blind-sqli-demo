package ua.chdtu.lab4.blind_sqli_demo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Locale;
import java.util.Set;

@Component
public class SuspiciousLoginLogger extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(SuspiciousLoginLogger.class);

    private static final Set<String> MARKERS = Set.of(
            "'", "--", "/*", "*/", ";", "=", "SELECT", "UNION", "SLEEP"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String login = request.getParameter("login");

        if (login != null && containsMarker(login)) {
            log.warn("Підозріле значення login від {}: {}",
                    request.getRemoteAddr(), login);
        }

        filterChain.doFilter(request, response);
    }

    private boolean containsMarker(String value) {
        String upper = value.toUpperCase(Locale.ROOT);
        return MARKERS.stream().anyMatch(upper::contains);
    }
}
