package com.sneha.wealth;

import static org.junit.jupiter.api.Assertions.assertFalse;

import com.sneha.wealth.service.PortfolioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class WealthApplicationTests {
    @Autowired PortfolioService portfolio;

    @Test
    void contextLoadsAndDemoDataIsSeeded() {
        assertFalse(portfolio.holdings().isEmpty());
    }
}
