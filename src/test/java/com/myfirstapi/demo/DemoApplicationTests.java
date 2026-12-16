package com.myfirstapi.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void helloDevuelveElSaludo() throws Exception {
		mvc.perform(get("/hello"))
			.andExpect(status().isOk())
			.andExpect(content().string("Hello, World to my First API!"));
	}

	@Test
	void sayHelloSaludaAlNombreRecibido() throws Exception {
		mvc.perform(post("/sayHello").contentType(MediaType.TEXT_PLAIN).content("Bluefire"))
			.andExpect(status().isOk())
			.andExpect(content().string("Hello, Bluefire"));
	}
}
