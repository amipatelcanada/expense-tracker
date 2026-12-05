CREATE TABLE expenses (
                          id        BIGSERIAL PRIMARY KEY,
                          title     VARCHAR(100)   NOT NULL,
                          amount    NUMERIC(10, 2) NOT NULL,
                          category  VARCHAR(20)    NOT NULL,
                          spent_on  DATE           NOT NULL,
                          username  VARCHAR(50)    NOT NULL
);

CREATE INDEX idx_expenses_username ON expenses (username);