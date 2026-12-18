package com.gym;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class GymManagementApplicationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void createMemberAndListIt() throws Exception {
        mvc.perform(post("/api/members").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Ravi\",\"phone\":\"9876543210\",\"email\":\"ravi@example.com\",\"plan\":\"QUARTERLY\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Ravi"))
                .andExpect(jsonPath("$.active").value(true));

        mvc.perform(get("/api/members")).andExpect(status().isOk());
        mvc.perform(get("/api/reports/summary")).andExpect(status().isOk());
    }

    @Test
    void invalidPhoneIsRejected() throws Exception {
        mvc.perform(post("/api/members").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Ravi\",\"phone\":\"123\",\"email\":\"ravi@example.com\",\"plan\":\"MONTHLY\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownMemberReturns404() throws Exception {
        mvc.perform(get("/api/members/9999")).andExpect(status().isNotFound());
    }
}
