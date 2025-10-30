package com.chobotar.webappsecurity;


/*
    @author  User
    @project  Web-app-security
    @class  AccessTests
    @version  1.0.0
    @since  30.10.2025 - 21.25
*/

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ActiveProfiles("test")
public class AccessTests {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeAll
    void beforeAll() {
        this.mockMvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    @WithAnonymousUser
    @DisplayName("Get all workers. Status is unauthorized (401)")
    public void whenAnonymousUserThenStatusUnauthorized() throws Exception {
        mockMvc.perform(get("/api/v1/workers"))
                .andExpect(status().isUnauthorized());

    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    @DisplayName("Get all workers as user. Status is ok (200)")
    void whenAuthenticatedUserGetAllWorkersThenStatusOk() throws Exception {
        mockMvc.perform(get("/api/v1/workers"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "admin", roles = {"USER"})
    @DisplayName("Enter '/api/v1/workers/hello/user' as user. Status is ok (200)")
    void whenAuthenticatedUserGetHelloUserThenStatusOk() throws Exception {
        mockMvc.perform(get("/api/v1/workers/hello/user"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    @DisplayName("Enter '/api/v1/workers/hello/user' as admin. Status is forbidden (403)")
    void whenAuthenticatedAdminGetHelloUserThenStatusForbidden() throws Exception {
        mockMvc.perform(get("/api/v1/workers/hello/user"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    @DisplayName("Enter '/api/v1/workers/hello/admin' as admin. Status is ok (200)")
    void whenAuthenticatedAdminGetHelloAdminThenStatusOk() throws Exception {
        mockMvc.perform(get("/api/v1/workers/hello/admin"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    @DisplayName("Enter '/api/v1/workers/hello/admin' as user. Status is forbidden (403)")
    void whenAuthenticatedUserGetHelloAdminThenStatusForbidden() throws Exception {
        mockMvc.perform(get("/api/v1/workers/hello/admin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "superadmin", password = "superadmin", roles = {"SUPERADMIN"})
    @DisplayName("Enter '/api/v1/workers/hello/superadmin' as superadmin. Status is ok (200)")
    void whenAuthenticatedSuperAdminGetHelloSuperAdminThenStatusOk() throws Exception {
        mockMvc.perform(get("/api/v1/workers/hello/superadmin"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    @DisplayName("Enter '/api/v1/workers/hello/superadmin' as admin. Status is forbidden (403)")
    void whenAuthenticatedAdminGetHelloSuperAdminThenStatusForbidden() throws Exception {
        mockMvc.perform(get("/api/v1/workers/hello/superadmin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    @DisplayName("Delete worker with ObjectId of '1'. Status is forbidden (403)")
    void whenAuthenticatedAdminDeleteWorkerThenStatusForbidden() throws Exception {
        mockMvc.perform(delete("/api/v1/workers/1"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "superadmin", password = "superadmin", roles = {"SUPERADMIN"})
    @DisplayName("Delete worker with ObjectId of '1'. Status is ok (200)")
    void whenAuthenticatedSuperAdminDeleteWorkerThenStatusOk() throws Exception {
        mockMvc.perform(delete("/api/v1/workers/1"))
                .andExpect(status().isOk());
    }

}
