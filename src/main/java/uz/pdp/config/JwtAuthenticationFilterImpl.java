package uz.pdp.config;

import org.springframework.security.core.userdetails.UserDetailsService;

public class JwtAuthenticationFilterImpl extends JwtAuthenticationFilter {
    public JwtAuthenticationFilterImpl(JwtService jwtService, UserDetailsService userDetailsService) {
        super(jwtService, userDetailsService);
    }
}
