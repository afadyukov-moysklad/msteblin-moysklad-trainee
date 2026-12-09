package io.github.msteblin.Marketplace.entity.customer.dto;

import io.github.msteblin.Marketplace.entity.account.Account;
import io.github.msteblin.Marketplace.entity.account.dto.AccountDTO;
import io.github.msteblin.Marketplace.entity.customer.Customer;

import java.util.UUID;

// DTO для получения покупателя с БД
public record CustomerDTO(UUID id, AccountDTO account, String name) {
    public static CustomerDTO fromCustomer(Customer customer) {
        Account customersAccount = customer.getAccount();
        return new CustomerDTO(customer.getId(), AccountDTO.fromAccount(customersAccount), customer.getName());
    }
}
