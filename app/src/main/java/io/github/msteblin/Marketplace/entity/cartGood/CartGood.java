package io.github.msteblin.Marketplace.entity.cartGood;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Entity
@Table(name = "cart_goods")
@Getter
@Setter
@ToString
@NoArgsConstructor(force = true)
public class CartGood {
    @EmbeddedId
    private CartGoodId id;

    @Column(name = "seller_id", nullable = false)
    private UUID sellerId;

    // TODO: decide if the check constraint belongs here
    @Column(name = "quantity", nullable = false)
    private int quantity = 0;

    @Column(name = "added_at", nullable = false)
    @NonNull
    private OffsetDateTime addedAt = OffsetDateTime.now();

    public CartGood(
            @NonNull UUID customerId,
            @NonNull UUID msGoodId,
            @NonNull UUID sellerId,
            int quantity
    ) {
        this.id = new CartGoodId(customerId, msGoodId);
        this.sellerId = sellerId;
        this.quantity = quantity;
        this.addedAt = OffsetDateTime.now(ZoneOffset.UTC);
    }
}
