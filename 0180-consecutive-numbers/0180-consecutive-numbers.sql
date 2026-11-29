-- if both prev1 and prev2 are same as curr (it is a 3 time repeatition)
select distinct temp.num as ConsecutiveNums from
(
    select id, num, LAG(num, 1, null) over() as prev1, LAG(num, 2, null) over() as prev2 from Logs
)
as temp
where num = temp.prev1 and temp.prev1 = temp.prev2;