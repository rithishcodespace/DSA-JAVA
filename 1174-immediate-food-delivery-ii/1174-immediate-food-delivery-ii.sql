select round((count(*) / (select count(distinct customer_id) from Delivery) * 100),2) as immediate_percentage
from
( -- find immediate first deliveries
    select customer_id from Delivery
    group by customer_id
    having min(order_date) = min(customer_pref_delivery_date)
)
as temp