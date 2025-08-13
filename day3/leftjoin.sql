SELECT o.product, c.name
FROM customers c
JOIN orders o
    ON c.customer_id = o.customer_id
GROUP BY o.product, c.name;

