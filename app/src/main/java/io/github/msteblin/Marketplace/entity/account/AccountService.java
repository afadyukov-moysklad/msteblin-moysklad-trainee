package io.github.msteblin.Marketplace.entity.account;

import io.github.msteblin.Marketplace.entity.account.dto.AccountCreationDTO;
import io.github.msteblin.Marketplace.entity.account.dto.AccountDTO;
import io.github.msteblin.Marketplace.exception.NotFoundException;
import io.micrometer.core.annotation.Counted;
import io.micrometer.core.annotation.Timed;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class AccountService {
    @Autowired
    @SuppressWarnings("unused")
    private final AccountRepository accountRepository;

    @Autowired
    @SuppressWarnings("unused")
    private PasswordEncoder passwordEncoder;

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "account", "operation", "create"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "account", "operation", "create"})
    @Transactional
    public AccountDTO createAccount(AccountCreationDTO accountCreationDTO) {
        Account account = new Account(accountCreationDTO.login(), passwordEncoder.encode(accountCreationDTO.password()));
        Account savedAccount = accountRepository.save(account);
        log.debug("Account: {}, saved account: {}", account, savedAccount);
        log.info("Created account, id={}", savedAccount.getId());
        return AccountDTO.fromAccount(savedAccount);
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "account", "operation", "get"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "account", "operation", "get"})
    @Transactional(readOnly = true)
    public AccountDTO getAccount(UUID id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("account id=" + id));
        log.debug("Account: {}", account);
        log.info("Returning account, id={}", account.getId());
        return AccountDTO.fromAccount(account);
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "account", "operation", "delete"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "account", "operation", "delete"})
    @Transactional
    public void deleteAccount(UUID id) {
        log.info("Deleting account, id={}", id);
        accountRepository.deleteById(id);
    }
}
