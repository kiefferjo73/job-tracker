package com.github.kiefferjo73.jobtracker;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("local")
public class ControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@ParameterizedTest
	@ValueSource(strings = { "/api/companies", "/api/job-positions", "/api/application-statuses", "/api/job-locations",
			"/api/work-arrangements", "/api/employment-types", "/api/job-applications",
			"/api/application-status-histories", "/api/job-application-notes", "/api/resumes" })
	void testEndpoints(String endpoint) throws Exception {
		mockMvc.perform(get(endpoint)).andDo(result -> {
			System.out.println("\n" + endpoint);
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk());
	}

	@ParameterizedTest
	@ValueSource(strings = { "/api/companies", "/api/job-positions", "/api/application-statuses", "/api/job-locations",
			"/api/work-arrangements", "/api/employment-types", "/api/job-applications",
			"/api/application-status-histories", "/api/job-application-notes", "/api/resumes" })
	void testById(String endpoint) throws Exception {
		mockMvc.perform(get(endpoint + "/1")).andDo(result -> {
			System.out.println("\n" + endpoint + "/1");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
	}

	@ParameterizedTest
	@ValueSource(strings = { "/api/companies", "/api/job-positions", "/api/application-statuses", "/api/job-locations",
			"/api/work-arrangements", "/api/employment-types", "/api/job-applications",
			"/api/application-status-histories", "/api/job-application-notes", "/api/resumes" })
	void testNotFound(String endpoint) throws Exception {
		mockMvc.perform(get(endpoint + "/99999")).andDo(result -> {
			System.out.println("\n" + endpoint + "/99999");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isNotFound());
	}

}