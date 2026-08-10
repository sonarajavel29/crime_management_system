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
                .authorizeHttpRequests(authorize -> authorize

                        .requestMatchers(HttpMethod.POST, "/api/auth/add/admin")
                        .permitAll()

                        .requestMatchers("/api/auth/login")
                        .permitAll()


                        //citizen
                        .requestMatchers(HttpMethod.POST, "/api/citizen/add")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/citizen/getall")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/citizen/getById/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/citizen/getByUsername/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.PUT, "/api/citizen/update/**")
                        .hasAnyAuthority("ADMIN", "CITIZEN")

                        .requestMatchers(HttpMethod.DELETE, "/api/citizen/delete/**")
                        .hasAuthority("ADMIN")

                        //officer

                        .requestMatchers(HttpMethod.POST, "/api/officer/add")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/officer/getall")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/officer/getById/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/officer/me")
                        .hasAuthority("OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/officer/by-station-head/**")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.PUT, "/api/officer/update/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.DELETE, "/api/officer/delete/**")
                        .hasAuthority("ADMIN")


                       // station api

                        .requestMatchers(HttpMethod.POST, "/api/station/add")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/station/getall")
                        .permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/station/getById/**")
                        .permitAll()

                        .requestMatchers(HttpMethod.PUT, "/api/station/update/**")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/station/delete/**")
                        .hasAuthority("ADMIN")

                        //stationHead

                        .requestMatchers(HttpMethod.POST, "/api/stationhead/add")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/stationhead/getall")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/stationhead/getById/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/stationhead/me")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.PUT, "/api/stationhead/update/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.DELETE, "/api/stationhead/delete/**")
                        .hasAuthority("ADMIN")

                        //officer-assign

                        .requestMatchers(HttpMethod.POST, "/api/officer-assignment/add")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/officer-assignment/getAll")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/officer-assignment/getById/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD", "OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/officer-assignment/officer-workload")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.PUT, "/api/officer-assignment/update/**")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.DELETE, "/api/officer-assignment/delete/**")
                        .hasAuthority("STATION_HEAD")

                       // incident

                        .requestMatchers(HttpMethod.POST, "/api/incident/add")
                        .hasAnyAuthority("CITIZEN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.PUT, "/api/incident/update-status/**")
                        .hasAnyAuthority("OFFICER", "STATION_HEAD")

                        .requestMatchers(HttpMethod.DELETE, "/api/incident/delete/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/incident/getall")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/incident/getByCitizenId/**")
                        .hasAnyAuthority("CITIZEN", "ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/incident/by-station-head/**")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/incident/by-officer/**")
                        .hasAuthority("OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/incident/getById/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.GET, "/api/incident/status/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.GET, "/api/incident/count-by-status")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/incident/count-by-type")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        //incident-history

                        .requestMatchers(HttpMethod.POST, "/api/incident-history/add")
                        .hasAnyAuthority("OFFICER", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/incident-history/by-incident/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.GET, "/api/incident-history/getAll")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/incident-history/getById/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.PUT, "/api/incident-history/update/**")
                        .hasAnyAuthority("OFFICER", "STATION_HEAD")

                        .requestMatchers(HttpMethod.DELETE, "/api/incident-history/delete/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                       //evidence

                        .requestMatchers(HttpMethod.POST, "/api/evidence/add")
                        .hasAuthority("OFFICER")

                        .requestMatchers(HttpMethod.POST, "/file/upload/{evidenceId}")
                        .hasAuthority("OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/evidence/by-officer/**")
                        .hasAuthority("OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/evidence/getall")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/evidence/getById/**")
                        .hasAnyAuthority("ADMIN","STATION_HEAD","OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/evidence/by-incident/**")
                        .authenticated()

                        .requestMatchers(HttpMethod.PUT, "/api/evidence/review/**")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/evidence/by-station-head/**")
                        .hasAuthority("STATION_HEAD")

                        .requestMatchers(HttpMethod.PUT, "/api/evidence/update/**")
                        .hasAnyAuthority("OFFICER", "STATION_HEAD")

                        .requestMatchers(HttpMethod.DELETE, "/api/evidence/delete/**")
                        .hasAuthority("STATION_HEAD")


                        // suspects

                        .requestMatchers(HttpMethod.POST, "/api/suspect/add")
                        .hasAnyAuthority("OFFICER", "STATION_HEAD")

                        .requestMatchers(HttpMethod.GET, "/api/suspect/getall")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD", "OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/suspect/getById/**")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD", "OFFICER")

                        .requestMatchers(HttpMethod.GET, "/api/suspect/search")
                        .hasAnyAuthority("ADMIN", "STATION_HEAD", "OFFICER")

                        .requestMatchers(HttpMethod.PUT, "/api/suspect/update/**")
                        .hasAnyAuthority("OFFICER", "STATION_HEAD")

                        .requestMatchers(HttpMethod.DELETE, "/api/suspect/delete/**")
                        .hasAuthority("STATION_HEAD")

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
