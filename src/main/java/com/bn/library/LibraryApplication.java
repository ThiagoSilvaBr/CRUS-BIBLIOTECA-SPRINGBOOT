package com.bn.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryApplication.class, args);
	}


    //O que falta fazer:
    //Adicionar a busca por author ou por nome do livro
    //Adicionar validação caso o usuario digite algo errado
    // entender como utilizar @Valid/@NotNull/@NotBlank
    //entender como adicionar um GET /books/pages/{pages}
    // como criar uma query findByPagesGreaterThan(int pages)
}
