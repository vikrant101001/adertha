package com.adertha.bora;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

// In-memory DB, and each test is rolled back so tests don't affect each other.
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:test")
@AutoConfigureMockMvc
@Transactional
class BoraControllerTests {

	@Autowired
	private MockMvc mvc;

	private void create(String json, int expectedStatus) throws Exception {
		mvc.perform(post("/api/boras").contentType(MediaType.APPLICATION_JSON).content(json))
				.andExpect(status().is(expectedStatus));
	}

	@Test
	void createsBora() throws Exception {
		mvc.perform(post("/api/boras").contentType(MediaType.APPLICATION_JSON)
				.content("{\"name\":\"  Adertha \",\"vision\":\"Reunite teams with their vision\"}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").isNotEmpty())
				.andExpect(jsonPath("$.name").value("Adertha"))
				.andExpect(jsonPath("$.vision").value("Reunite teams with their vision"))
				.andExpect(jsonPath("$.createdBy").value("vikthoi"))
				.andExpect(jsonPath("$.createdAt").isNotEmpty());
	}

	@Test
	void visionIsOptional() throws Exception {
		create("{\"name\":\"Adertha\"}", 201);
	}

	@Test
	void rejectsDuplicateNameIgnoringCase() throws Exception {
		create("{\"name\":\"Adertha\"}", 201);
		create("{\"name\":\"adertha\"}", 409);
	}

	@Test
	void rejectsBlankName() throws Exception {
		create("{\"name\":\"   \"}", 400);
		create("{}", 400);
	}

	@Test
	void listsBorasOldestFirst() throws Exception {
		create("{\"name\":\"First\"}", 201);
		create("{\"name\":\"Second\"}", 201);
		mvc.perform(get("/api/boras"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].name").value("First"))
				.andExpect(jsonPath("$[1].name").value("Second"));
	}

}
