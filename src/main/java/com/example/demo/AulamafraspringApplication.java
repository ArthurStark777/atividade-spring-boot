package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@SpringBootApplication
public class AulamafraspringApplication {
	
	@GetMapping("/contato")
	public String Getcontato() {
		return "contato buscado com sucesso!!";
	}

	@PostMapping("/contato")
	public String Postcontato() {
		return "contato criado com sucesso!!";
	}

	@PutMapping("/contato")
	public String Putcontato() {
		return "contato atualizado com sucesso!!";
	}

	@DeleteMapping("/contato")
	public String Deletecontato() {
		return "contato deletado com sucesso!!";
	}

	
	public static void main(String[] args) {
		SpringApplication.run(AulamafraspringApplication.class, args);
	}

}
