-- group by visited date
with cte1 as (
    select visited_on, sum(amount) as total_amount from Customer
    group by visited_on
),

cte2 as (
    select visited_on, 
    sum(total_amount) over (order by visited_on rows between 6 preceding and current row) as amount, -- curr + 6 preceding rows
    round((avg(total_amount) over (order by visited_on rows between 6 preceding and current row)),2) as average_amount
    from cte1
)

select * from cte2 -- pick days with have 6 days lag to it
where visited_on >= (select visited_on from cte2 order by visited_on limit 1)+6