package com.greentracker;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.data.mongodb.uri=mongodb://localhost:27017/test")
class GreenTrackerApplicationTests {

	@Test
	void contextLoads() {
		// Teste básico para verificar se o contexto do Spring carrega corretamente
	}

}
