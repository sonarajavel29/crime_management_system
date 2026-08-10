package com.cms.config;

import com.cms.service.MyUserSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final MyUserSecurityService myUserSecurityService;
    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securedFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize

                        // Auth API

                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers(HttpMethod.POST,
                                "/api/auth/add/admin").permitAll()

                        .requestMatchers("/api/auth/login").authenticated()

                        // Citizen API
                        .requestMatchers(HttpMethod.POST,
                                "/api/citizen/add").permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/citizen/getall")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/citizen/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/citizen/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,"/getByUsername/**").permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/citizen/delete/**")
                        .permitAll()

                        // Officer API

                        .requestMatchers(HttpMethod.GET,
                                "/api/officer/getall")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/officer/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.POST,
                                "/api/officer/add")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/officer/me"
                        ).hasAuthority("OFFICER")

                        .requestMatchers(HttpMethod.GET,
                                "/api/officer/by-station-head/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/officer/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/officer/delete/**")
                        .permitAll()


                        // Station APIs

                        .requestMatchers(HttpMethod.POST,
                                "/api/station/add")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/station/getall")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/station/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/station/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/station/delete/**")
                        .permitAll()


                        // Station Head APIs
                        .requestMatchers(HttpMethod.POST,
                                "/api/stationhead/add")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/stationhead/getall")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/stationhead/getById/**")
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/stationhead/me"
                        ).hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.PUT,
                                "/api/stationhead/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/stationhead/delete/**")
                        .permitAll()



                        // Officer Assignment APIs

                        .requestMatchers(HttpMethod.POST,
                                "/api/officer-assignment/add")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/officer-assignment/getAll")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/officer-assignment/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/officer-assignment/officer-workload")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/officer-assignment/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/officer-assignment/delete/**")
                        .permitAll()


                        // Incident API
                        .requestMatchers(HttpMethod.POST,
                                "/api/incident/add")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/incident/update-status/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/incident/delete/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/getall").permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/getByCitizenId/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/by-station-head/**"
                        )
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/by-officer/**")
                        .permitAll()


                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/status/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/count-by-status")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident/count-by-type")
                        .permitAll()


                        // Incident History api

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident-history/by-incident/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident-history/getAll").permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/incident-history/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/incident-history/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/incident-history/delete/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.POST, "/api/incident-history/add").
                        permitAll()


                        // Evidence API

                        .requestMatchers(HttpMethod.GET,
                                "/api/evidence/by-officer/**")
                        .permitAll()
                        .requestMatchers(HttpMethod.GET,
                                "/api/evidence/getall")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/evidence/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET,
                                "/api/evidence/by-incident/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.POST,
                                "/api/evidence/add")
                        .permitAll()

                        .requestMatchers(HttpMethod.POST,"/file/upload/{evidenceId}").permitAll()
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/evidence/review/**"
                        )
                        .permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/evidence/by-station-head/**"
                        )
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT,
                                "/api/evidence/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE,
                                "/api/evidence/delete/**")
                        .hasAuthority("STATION_HEAD")

                        // suspect APIS

                        .requestMatchers(HttpMethod.POST, "/suspect/add")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/suspect/getall")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/suspect/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/suspect/search")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT, "/suspect/update/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.DELETE, "/suspect/delete/**")
                        .permitAll()

                        .anyRequest().authenticated()
                )
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder getEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authProvider(){
        DaoAuthenticationProvider dao = new DaoAuthenticationProvider(myUserSecurityService);
        dao.setPasswordEncoder(getEncoder());
        return dao;
    }


}
