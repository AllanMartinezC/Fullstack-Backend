package com.huerto_hogar.huerto_hogar.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

      
        String authHeader = request.getHeader("Authorization");
        String correo = null;
        String token = null;

       
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
     
            correo = jwtUtil.validarToken(token);
        }

 
        if (correo != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        
            UserDetails userDetails = userDetailsService.loadUserByUsername(correo);

          
            if (userDetails != null) {
                UsernamePasswordAuthenticationToken authToken = 
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
       
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 4. Continuar con la petición
        filterChain.doFilter(request, response);
    }
}