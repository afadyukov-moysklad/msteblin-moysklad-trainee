package io.github.msteblin.Marketplace.sharding;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ShardResolver {
    public static final int SHARD_COUNT = 2;

    public int resolve(UUID customerId) {
        return Math.floorMod(customerId.hashCode(), SHARD_COUNT);
    }
}
