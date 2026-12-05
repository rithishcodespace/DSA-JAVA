-- p_id => parent_id

select id, 
case 
    when p_id is null then 'Root'
    when id in (select distinct p_id from Tree group by p_id having count(*) >= 1) then 'Inner'
    else 'Leaf'
    end as type
from Tree;

