package com.adertha;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Tests use a throwaway in-memory DB, never the user's real data.
@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:test")
class AderthaApplicationTests {

	@Test
	void contextLoads() {
	}

}
