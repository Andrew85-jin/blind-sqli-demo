package ua.chdtu.lab4.blind_sqli_demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CheckControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void injectionPayloadsAreTreatedAsLiteralData() throws Exception {
        mvc.perform(get("/check").param("login", "admin' AND 1=1--"))
                .andExpect(status().isOk())
                .andExpect(content().string("Логін доступний"));

        mvc.perform(get("/check").param("login", "admin' AND 1=0--"))
                .andExpect(status().isOk())
                .andExpect(content().string("Логін доступний"));
    }

    @Test
    void legitimateLoginStillWorks() throws Exception {
        mvc.perform(get("/check").param("login", "admin"))
                .andExpect(status().isOk())
                .andExpect(content().string("Логін зайнятий"));

        mvc.perform(get("/check").param("login", "noSuchUser"))
                .andExpect(status().isOk())
                .andExpect(content().string("Логін доступний"));
    }

    @Test
    void apostropheInValueIsHandledCorrectly() throws Exception {
        mvc.perform(get("/check").param("login", "O'Brien"))
                .andExpect(status().isOk())
                .andExpect(content().string("Логін доступний"));
    }

    @Test
    void vulnerableEndpointStillDemonstratesTheProblem() throws Exception {
        mvc.perform(get("/check-vulnerable").param("login", "admin' AND 1=1--"))
                .andExpect(status().isOk())
                .andExpect(content().string("Логін зайнятий"));

        mvc.perform(get("/check-vulnerable").param("login", "admin' AND 1=0--"))
                .andExpect(status().isOk())
                .andExpect(content().string("Логін доступний"));
    }
}