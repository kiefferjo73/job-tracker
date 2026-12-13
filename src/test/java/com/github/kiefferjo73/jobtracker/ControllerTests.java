package com.github.kiefferjo73.jobtracker;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.handler;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

//@formatter:off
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
		mockMvc.perform(get(endpoint + "/99999")).andExpect(status().isNotFound());
	}

	@Test
	@Transactional
	void testCreateCompany() throws Exception {
		mockMvc.perform(post("/api/companies").contentType(MediaType.APPLICATION_JSON).content("""
				{
				    "name": "JUnit Test Company",
				    "address": "Sanford, ME",
				    "phone": "207-555-0100"
				}
				""")).andDo(result -> {
			System.out.println("\nPOST /api/companies");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.name").value("JUnit Test Company"))
				.andExpect(jsonPath("$.address").value("Sanford, ME"))
				.andExpect(jsonPath("$.phone").value("207-555-0100"));
	}

	@Test
	@Transactional
	void testCreateApplicationStatus() throws Exception {
		mockMvc.perform(post("/api/application-statuses").contentType(MediaType.APPLICATION_JSON).content("""
				{
				    "status": "Second Interview Scheduled"
				}
				""")).andDo(result -> {
			System.out.println("\nPOST /api/application-statuses");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.status").value("Second Interview Scheduled"));
	}

	@Test
	@Transactional
	void testCreateApplicationStatusHistory() throws Exception {
		mockMvc.perform(post("/api/application-status-histories").contentType(MediaType.APPLICATION_JSON).content("""
				  {
				"jobApplication": {
					"id": 1
				},
				"applicationStatus": {
					"id": 1
				},
				      "statusDate": "2026-12-06T15:38:00"
				  }
				  """)).andDo(result -> {
			System.out.println("\nPOST /api/application-status-histories");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.jobApplication.id").value(1))
				.andExpect(jsonPath("$.applicationStatus.id").value(1))
				.andExpect(jsonPath("$.statusDate").value("2026-12-06T15:38:00"));
	}

	@Test
	@Transactional
	void testCreateEmploymentType() throws Exception {
		mockMvc.perform(post("/api/employment-types").contentType(MediaType.APPLICATION_JSON).content("""
				{
				    "type": "Temporary W2"
				}
				""")).andDo(result -> {
			System.out.println("\nPOST /api/employment-types");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.type").value("Temporary W2"));
	}

	@Test
	@Transactional
	void testCreateJobApplication() throws Exception {
		mockMvc.perform(post("/api/job-applications").contentType(MediaType.APPLICATION_JSON).content("""
				  {

				"company": {
					"id": 1
				},

				"jobPosition": {
					"id": 1
				},

				"jobLocation": {
					"id": 1
				},
				"workArrangement": {
					"id": 1
				},
				"employmentType": {
					"id": 1
				},
				"resume": {
					"id": 1
				},

				      "advertisedMinPay" : 100000,
				      "advertisedMaxPay" : 100000,
				      "advertisedDate" : "2026-12-06T15:38:00",
				      "url" : "http://testjob.com",
				      "description" : "test job"
				  }
				  """)).andDo(result -> {
			System.out.println("\nPOST /api/job-applications");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.company.id").value(1)).andExpect(jsonPath("$.jobPosition.id").value(1))
				.andExpect(jsonPath("$.jobLocation.id").value(1)).andExpect(jsonPath("$.workArrangement.id").value(1))
				.andExpect(jsonPath("$.employmentType.id").value(1)).andExpect(jsonPath("$.resume.id").value(1))
				.andExpect(jsonPath("$.advertisedMinPay").value(100000))
				.andExpect(jsonPath("$.advertisedMaxPay").value(100000))
				.andExpect(jsonPath("$.advertisedDate").value("2026-12-06T15:38:00"))
				.andExpect(jsonPath("$.url").value("http://testjob.com"))
				.andExpect(jsonPath("$.description").value("test job"));
	}

	@Test
	@Transactional
	void testCreateJobApplicationNotes() throws Exception {
		mockMvc.perform(post("/api/job-application-notes").contentType(MediaType.APPLICATION_JSON).content("""
				  {

				"jobApplication": {
					"id": 1
				},

				"applicationStatusHistory": {
					"id": 1
				},
				      "noteDate" : "2026-12-06T15:38:00",
				      "note" : "job notes test text"
				  }
				  """)).andDo(result -> {
			System.out.println("\nPOST /api/job-application-notes");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.jobApplication.id").value(1))
				.andExpect(jsonPath("$.applicationStatusHistory.id").value(1))
				.andExpect(jsonPath("$.noteDate").value("2026-12-06T15:38:00"))
				.andExpect(jsonPath("$.note").value("job notes test text"));
	}

	@Test
	@Transactional
	void testCreateJobLocation() throws Exception {
		mockMvc.perform(post("/api/job-locations").contentType(MediaType.APPLICATION_JSON).content("""
				{
				    "city": "Rochester",
				    "state": "NH",
				    "country": "USA"
				}
				""")).andDo(result -> {
			System.out.println("\nPOST /api/job-locations");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.city").value("Rochester")).andExpect(jsonPath("$.state").value("NH"))
				.andExpect(jsonPath("$.country").value("USA"));
	}

	@Test
	@Transactional
	void testCreateJobPosition() throws Exception {
		mockMvc.perform(post("/api/job-positions").contentType(MediaType.APPLICATION_JSON).content("""
				{
				    "title": "Janitor"
				}
				""")).andDo(result -> {
			System.out.println("\nPOST /api/job-positions");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.title").value("Janitor"));
	}

	@Test
	@Transactional
	void testCreateResumes() throws Exception {
		mockMvc.perform(post("/api/resumes").contentType(MediaType.APPLICATION_JSON).content("""
				{
				    "name" : "test resume",
				    "fileName" : "test_resume.txt",
				    "fileContent": "SGVsbG8=",
				    "createdDate" : "2026-12-06T15:38:00"
				}
				""")).andDo(result -> {
			System.out.println("\nPOST /api/resumes");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.name").value("test resume"))
				.andExpect(jsonPath("$.fileName").value("test_resume.txt"))
				.andExpect(jsonPath("$.fileContent").value("SGVsbG8="))
				.andExpect(jsonPath("$.createdDate").value("2026-12-06T15:38:00"));
	}

	@Test
	@Transactional
	void testCreateWorkArrangement() throws Exception {
		mockMvc.perform(post("/api/work-arrangements").contentType(MediaType.APPLICATION_JSON).content("""
				{
				    "arrangement": "test arrangement"
				}
				""")).andDo(result -> {
			System.out.println("\nPOST /api/work-arrangements");
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.arrangement").value("test arrangement"));
	}

	@Test
	@Transactional
	void testUpdateCompany() throws Exception {
		MvcResult result = mockMvc.perform(post("/api/companies").contentType(MediaType.APPLICATION_JSON).content("""
					{
				    "name": "JUnit Test Company",
				    "address": "Sanford, ME",
				    "phone": "207-555-0100"
				}
				""")).andDo(r -> {
			System.out.println("\nPOST /api/companies");
			System.out.println(r.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.name").value("JUnit Test Company"))
				.andExpect(jsonPath("$.address").value("Sanford, ME"))
				.andExpect(jsonPath("$.phone").value("207-555-0100")).andReturn();

		String response = result.getResponse().getContentAsString();

		ObjectMapper mapper = new ObjectMapper();

		JsonNode node = mapper.readTree(response);

		int id = node.get("id").asInt();

		String endpoint = "/api/companies/";

		mockMvc.perform(put(endpoint + id).contentType(MediaType.APPLICATION_JSON).content("""
					{
				    "name": "JUnit Test Corporation",
				    "address": "Rochester, NH",
				    "phone": "603-555-0100"
				}
				""")).andDo(r -> {
			System.out.println("\nPUT " + endpoint + id);
			System.out.println(r.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(id))
				.andExpect(jsonPath("$.name").value("JUnit Test Corporation"))
				.andExpect(jsonPath("$.address").value("Rochester, NH"))
				.andExpect(jsonPath("$.phone").value("603-555-0100"));

		mockMvc.perform(get(endpoint + id)).andDo(result2 -> {
			System.out.println("\n" + endpoint + id);
			System.out.println(result2.getResponse().getContentAsString());
		}).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(id))
				.andExpect(jsonPath("$.name").value("JUnit Test Corporation"))
				.andExpect(jsonPath("$.address").value("Rochester, NH"))
				.andExpect(jsonPath("$.phone").value("603-555-0100"));

	}

	private static Stream<Arguments> updateData() {
		return Stream.of(
			Arguments.of("/api/companies/", """
				{
						"name": "JUnit Test Company",
				  		"address": "Sanford, ME",
				  		"phone": "207-555-0100"
				}
				""",
				"updateCompany"), 
			Arguments.of("/api/application-statuses/", """
				{
						"status": "Second Interview Scheduled"
				}
				""",
				"updateApplicationStatus"), 
			Arguments.of("/api/employment-types/", """
				{
				    "type": "Temporary W2"
				}
				""",
				"updateEmploymentType"), 
			Arguments.of("/api/job-applications/", """
				{
					"company": {
					"id": 1
				},
					"jobPosition": {
					"id": 1
				},
					"jobLocation": {
					"id": 1
				},
					"workArrangement": {
					"id": 1
				},
					"employmentType": {
					"id": 1
				},
					"resume": {
					"id": 1
				},
				      "advertisedMinPay" : 100000,
				      "advertisedMaxPay" : 100000,
				      "advertisedDate" : "2026-12-06T15:38:00",
				      "url" : "http://testjob.com",
				      "description" : "test job"
				}
				""",
				"updateJobApplication"),
			Arguments.of("/api/job-locations/", """
				{
					"city": "Rochester",
				    "state": "NH",
				    "country": "USA"
				}
				""",
				"updateJobLocation"), 
			Arguments.of("/api/job-positions/", """
				{
					"title": "Janitor"
				}
				""",
				"updateJobPosition"), 
			Arguments.of("/api/resumes/", """
				{
					"name" : "test resume",
				    "fileName" : "test_resume.txt",
				    "fileContent": "SGVsbG8=",
				    "createdDate" : "2026-12-06T15:38:00"
				}
				""",
				"updateResume"), 
			Arguments.of("/api/work-arrangements/", """
				{
					  "arrangement": "test arrangement"
				}
				""",
				"updateWorkArrangement")
			);
	}

	@ParameterizedTest
	@MethodSource("updateData")
	@Transactional
	void parameterizedTestUpdateNotFound(String endpoint, String json, String methodName) throws Exception {

		int id = 99999;

		mockMvc.perform(put(endpoint + id).contentType(MediaType.APPLICATION_JSON).content(json)).andDo(result -> {
			System.out.println("\nPUT " + endpoint + id);
			System.out.println(result.getResponse().getContentAsString());
		}).andExpect(status().isNotFound())
				.andExpect(handler().methodName(methodName));

	}

}