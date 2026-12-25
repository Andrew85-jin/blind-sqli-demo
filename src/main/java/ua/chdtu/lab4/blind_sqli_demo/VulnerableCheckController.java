package ua.chdtu.lab4.blind_sqli_demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VulnerableCheckController {
    private final JdbcTemplate jdbc;

    public VulnerableCheckController(JdbcTemplate jdbc){
        this.jdbc = jdbc;
    }

    @GetMapping("/check-vulnerable")
    public String checkVulnerable(@RequestParam String login){
        String sql = "SELECT COUNT(*) FROM users WHERE login = '" + login + "'";
        Long count = jdbc.queryForObject(sql, Long.class);

        return (count != null && count > 0)
                ?"Логін зайнятий"
                :"Логін доступний";
    }
}
