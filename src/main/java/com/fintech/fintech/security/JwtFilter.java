package com.fintech.fintech.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Service
public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    private final MyCustomUserDetailsService myCustomUserDetailsService;

    public JwtFilter(JwtUtil jwtUtil,MyCustomUserDetailsService myCustomUserDetailsService) {
        this.jwtUtil = jwtUtil;
        this.myCustomUserDetailsService = myCustomUserDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path = request.getServletPath();
        if (path.startsWith("/api/user/login") || path.startsWith("/api/user/register")) {
            filterChain.doFilter(request, response);
            return;
        }
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            String tokenValue = token.substring(7);
            String phone = jwtUtil.extractPhone(tokenValue);
            try{
                UserDetails user = myCustomUserDetailsService.loadUserByUsername(phone);
                System.out.println("User1: " + user.toString()+" token: "+tokenValue+" phone: "+user.getUsername());
                if(jwtUtil.validateToken(tokenValue, user.getUsername())){
                    if(SecurityContextHolder.getContext().getAuthentication() == null) {
                        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                        SecurityContextHolder.getContext().setAuthentication(authentication);
                        System.out.println("User2: " + user.toString()+" token: "+tokenValue+" phone: "+user.getUsername());
                    }
                    System.out.println("User3: " + user.toString()+" token: "+tokenValue+" phone: "+user.getUsername());
                }else {
                    System.out.println("User4: " + user.toString()+" token: "+tokenValue+" phone: "+user.getUsername());
                    response.setContentType("application/json");
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("{\"status\":\"unauthorized1\",\"message\":\"Invalid token\",\"code\":401}");
                    return;
                }

            }
            catch (Exception e) {
                System.out.println("User4: " + e.toString());
                response.setContentType("application/json");
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("{\"status\":\"unauthorized2\",\"message\":\"Invalid token\",\"code\":401}");
                return;
            }
            filterChain.doFilter(request, response);
        }
        else {
            response.setContentType("application/json");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("{\"status\":\"unauthorized3\",\"message\":\"Invalid token\",\"code\":401}");
            return;
        }
    }
}
