package ua.chdtu.lab4.blind_sqli_demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckController {
    private final JdbcTemplate jdbc;

    public CheckController(JdbcTemplate jdbc){
        this.jdbc = jdbc;
    }

    @GetMapping("/check")
    public String check(@RequestParam String login){
        Long count = jdbc.queryForObject(
                "SELECT COUNT(*) FROM users WHERE login = ?",
                Long.class,
                login
        );
        return (count != null && count > 0)
                ?"Логін зайнятий"
                :"Логін доступний";
    }
}
