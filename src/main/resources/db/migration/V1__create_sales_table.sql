CREATE TABLE sales(
    id UUID PRIMARY KEY,
    seller_id UUID NOT NULL,
    amount NUMERIC(19,2) NOT NULL CHECK(amount>0),
    status varchar(20) NOT NULL CHECK (status IN ('PENDING', 'CONFIRMED')),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);
