package org.JUnitFirstTests.service;

import org.JUnitFirstTests.dominio.Person;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonServiceTest {
    private Person adult;
    private Person notAdult;
    private PersonService personService;
    private Person personN;

    @BeforeEach
        // executado antes ded cada teste unitario
    void setUp() {
        adult = new Person(18);
        notAdult = new Person(15); // sempre cria um objeto novo
        personService = new PersonService();
        personN = null;
    }

    @Test
    @DisplayName("uma pessoa não deveria ser adulta com MENOS de 18 anos")
    void isAdult_ReturnFalse_WhenAgeIsLowerThan18() {
        Assertions.assertFalse(personService.isAdult(notAdult));
    }

    @Test
    @DisplayName("uma pessoa DEVE ser adulta com MAIS de 18 anos")
    void isAdult_ReturnTrue_WhenAgeIsGreaterThan18() {
        Assertions.assertTrue(personService.isAdult(adult));
    }

    @Test
    @DisplayName("lançar illegal argument exception se nao for adulto")
    void isAdult_Mostrar_IllegalArgument() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> personService.isAdult(personN),
                "Erro irmao");
    }
}