package io.github.msteblin.Marketplace.cartGood;

import io.github.msteblin.Marketplace.cartGood.dto.CartGoodCreationDTO;
import io.github.msteblin.Marketplace.cartGood.dto.CartGoodDTO;
import io.github.msteblin.Marketplace.customer.Customer;
import io.github.msteblin.Marketplace.exception.NotFoundException;
import io.github.msteblin.Marketplace.seller.Seller;
import io.micrometer.core.annotation.Counted;
import io.micrometer.core.annotation.Timed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@SuppressWarnings("unused")
public class CartGoodService {
    @Autowired
    @SuppressWarnings("unused")
    private CartGoodRepository cartGoodRepository;

    private CartGoodDTO _createCartGood(CartGoodCreationDTO dto, CartGoodId id) {
        CartGood cartGood = new CartGood(
                new Customer(id.getCustomerId()),
                id.getMsGoodId(),
                new Seller(dto.sellerId()),
                dto.quantity()
        );
        CartGood savedCartGood = cartGoodRepository.save(cartGood);
        log.debug("Cart good: {}, saved cart good: {}", cartGood, savedCartGood);
        log.info("Created cart good, id={}", savedCartGood.getId());
        return CartGoodDTO.fromCartGood(savedCartGood);
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "create"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "create"})
    @Transactional
    public CartGoodDTO createCartGood(CartGoodCreationDTO dto, UUID customerId, UUID msGoodId) {
        return _createCartGood(dto, new CartGoodId(customerId, msGoodId));
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "create"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "create"})
    @Transactional
    public CartGoodDTO createCartGood(CartGoodCreationDTO dto, CartGoodId id) {
        return _createCartGood(dto, id);
    }

    private CartGoodDTO _getCartGood(CartGoodId id) {
        // TODO: commonize
        CartGood cartGood = cartGoodRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("cart good id=" + id));
        log.debug("Cart good: {}", cartGood);
        log.info("Returning cart good, id={}", cartGood.getId());
        return CartGoodDTO.fromCartGood(cartGood);
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "get"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "get"})
    @Transactional(readOnly = true)
    public CartGoodDTO getCartGood(UUID customerId, UUID msGoodId) {
        return _getCartGood(new CartGoodId(customerId, msGoodId));
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "get"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "create"})
    @Transactional(readOnly = true)
    public CartGoodDTO getCartGood(CartGoodId id) {
        return _getCartGood(id);
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "list"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "list"})
    @Transactional(readOnly = true)
    public List<CartGoodDTO> getCustomerCartGoods(UUID customerId) {
        List<CartGood> cartGoods = cartGoodRepository.findAllByCustomerId(customerId);
        log.debug("Cart goods: {}", cartGoods);
        log.info("Returning {} cart goods", cartGoods.size());
        return cartGoods.stream().map(CartGoodDTO::fromCartGood).toList();
    }

    private void _deleteCartGood(CartGoodId id) {
        log.info("Deleting cart good, id={}", id);
        cartGoodRepository.deleteById(id);
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "delete"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "delete"})
    @Transactional
    public void deleteCartGood(UUID customerId, UUID msGoodId) {
        _deleteCartGood(new CartGoodId(customerId, msGoodId));
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "delete"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "delete"})
    @Transactional
    public void deleteCartGood(CartGoodId id) {
        _deleteCartGood(id);
    }

    // TODO: implement
    private void _processCartGood(CartGoodId id) {
        // TODO: submit an order
        // deleteCartGood(id);
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "process"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "process"})
    @Transactional
    public void processCartGood(UUID customerId, UUID msGoodId) {
        _processCartGood(new CartGoodId(customerId, msGoodId));
    }

    @Timed(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "process"})
    @Counted(value = "moysklad-trainee.operation", extraTags = {"entity", "cart_good", "operation", "process"})
    @Transactional
    public void processCartGood(CartGoodId id) {
        _processCartGood(id);
    }

}
