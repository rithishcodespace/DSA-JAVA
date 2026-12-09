select e1.employee_id, ifnull(e2.salary,0) as bonus from Employees e1
left join (
    select employee_id, salary from Employees
    where employee_id%2 = 1 and name not like 'M%'
) as e2
on e1.employee_id = e2.employee_id
order by e1.employee_id;
