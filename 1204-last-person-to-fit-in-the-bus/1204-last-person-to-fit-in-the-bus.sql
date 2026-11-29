select person_name from 
(
    select person_name, sum(weight) over(order by turn) as running_wt from Queue
) 
as temp
where temp.running_wt <= 1000
order by temp.running_wt desc
limit 1;