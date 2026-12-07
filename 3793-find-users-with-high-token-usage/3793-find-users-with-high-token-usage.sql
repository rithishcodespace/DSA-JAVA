select user_id, count(*) as prompt_count, round(avg(tokens),2) as avg_tokens from prompts p1
group by user_id
having count(*) >= 3 and exists ( -- correlated subquery
    select 1 from prompts p2
    where p1.user_id = p2.user_id and p2.tokens > (
        select avg(tokens) from prompts p3
        where p1.user_id = p3.user_id
    )
)
order by avg_tokens desc