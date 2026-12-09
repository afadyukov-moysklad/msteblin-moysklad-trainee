package io.github.msteblin.Marketplace.account;

import io.github.msteblin.Marketplace.entity.account.Account;
import io.github.msteblin.Marketplace.entity.account.AccountRepository;
import io.github.msteblin.Marketplace.entity.seller.Seller;
import io.github.msteblin.Marketplace.entity.seller.SellerRepository;
import io.github.msteblin.Marketplace.entity.seller.SellerService;
import io.github.msteblin.Marketplace.entity.seller.dto.SellerCreationDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

@SpringBootTest
@Testcontainers
@SuppressWarnings("unused")
public class SellerServiceIntegrationTest {
    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:18-alpine");
    @Autowired
    SellerRepository sellerRepository;
    @Autowired
    AccountRepository accountRepository;
    @Autowired
    SellerService sellerService;

    String token;

    @BeforeEach
    void setup() {
        token = "token";
    }

    @Test
    public void createSeller() {
        Account account = new Account();
        account.setLogin("test");
        account.setHash("test");
        Account savedAccount = accountRepository.saveAndFlush(account);

        sellerService.createSeller(new SellerCreationDTO(savedAccount.getId(), token));

        List<Seller> sellers = sellerRepository.findAll();
        assertThat(sellers).hasSize(1);

        Seller seller = sellers.getFirst();
        assertThat(seller.getId()).isNotNull();
        assertThat(seller.getAccount().getId()).isEqualTo(savedAccount.getId());
        assertThat(seller.getMsToken()).isEqualTo(token);
    }
}
