package com.example.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.sql.DataSource;
import java.security.Principal;
import java.util.Map;

@SpringBootApplication
public class SecurityApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecurityApplication.class, args);
    }

    @Bean
    Customizer<HttpSecurity> securityCustomizer() {
        return security -> security
                .webAuthn(a -> a.rpId("localhost").rpName("yow").allowedOrigins("http://localhost:8080"))
                .oneTimeTokenLogin(t -> t
                        .tokenGenerationSuccessHandler(
                                (request, response, oneTimeToken) -> {

                                    response.getWriter().println("you've got console mail!");
                                    response.setHeader(HttpHeaders.CONTENT_TYPE, MediaType.TEXT_PLAIN_VALUE);

                                    var msg = oneTimeToken.getUsername() + ", plz go to http://localhost:8080/login/ott?token=" +
                                            oneTimeToken.getTokenValue();
                                    IO.println(msg);
                                }
                        ));
    }

    @Bean
    JdbcUserDetailsManager jdbcUserDetailsManager(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }
}

@Controller
@ResponseBody
class HelloController {

    @GetMapping("/")
    Map<String, String> hi(Principal principal) {
        return Map.of("message", "hello, " + principal.getName());
    }
}