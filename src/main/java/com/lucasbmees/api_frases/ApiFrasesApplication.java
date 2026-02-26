//package com.lucasbmees.api_frases;
//
//import com.lucasbmees.api_frases.main.Main;
//import com.lucasbmees.api_frases.repository.FraseRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class ApiFrasesApplication implements CommandLineRunner {
//
//	public static void main(String[] args) {
//		SpringApplication.run(ApiFrasesApplication.class, args);
//	}
//
//	@Autowired
//	private FraseRepository fraseRepository;
//
//	@Override
//	public void run(String... args) throws Exception {
//		Main main = new Main(fraseRepository);
//		main.exibirMenu();
//	}
//}