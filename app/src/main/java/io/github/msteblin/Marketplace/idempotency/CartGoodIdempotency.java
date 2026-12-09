package io.github.msteblin.Marketplace.idempotency;

import io.github.msteblin.Marketplace.entity.cartGood.dto.CartGoodDTO;

public record CartGoodIdempotency(String requestHash, CartGoodStatus status, CartGoodDTO response) {
}
