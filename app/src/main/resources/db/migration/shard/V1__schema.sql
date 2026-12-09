create table cart_goods (
    customer_id uuid not null,
    ms_good_id uuid not null,

    seller_id uuid not null,
    quantity integer not null check (quantity > 0),
    added_at timestamptz not null default current_timestamp,

    primary key (customer_id, ms_good_id)
);

create index idx_cart_goods_seller_id on cart_goods (seller_id);
