package io.github.msteblin.Marketplace.entity.cartGood.dto;

import io.github.msteblin.Marketplace.entity.cartGood.CartGood;

import java.time.OffsetDateTime;
import java.util.UUID;

// DTO для получения элемента корзины с БД
public record CartGoodDTO(UUID customerId, UUID sellerId, UUID msGoodId, int quantity, OffsetDateTime addedAt) {
    public static CartGoodDTO fromCartGood(CartGood cartGood) {
        return new CartGoodDTO(
                cartGood.getId().getCustomerId(),
                cartGood.getSellerId(),
                cartGood.getId().getMsGoodId(),
                cartGood.getQuantity(),
                cartGood.getAddedAt()
        );
    }
}
