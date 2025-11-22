package io.github.gabiruzio.libraryapi.repository;

import io.github.gabiruzio.libraryapi.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
public class TransactionsTest {

    @Autowired
    TransactionService transactionService;

    @Test
    void transactionTest() {
        transactionService.execute();
    }
}
