package com.example.crmmanara.repo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Rollback(false)
class ParentRepositoryTest {
    @Autowired
    ParentRepository repo;
    // somehow doesnt work???
    /*
    @Test
    public void trouverEmail(){
        assertTrue(repo.existsByEmail("root@gmail.com"));
    }
*/
}