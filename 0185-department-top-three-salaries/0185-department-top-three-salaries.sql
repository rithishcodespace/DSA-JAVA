select temp.dept_name as Department, temp.emp_name as Employee, temp.salary as Salary from 
(   
    select e.id, e.name as emp_name, e.salary, d.name as dept_name, 
    DENSE_RANK() OVER(partition by e.departmentId order by e.salary desc) as salary_rank from Employee e
    left join Department d
    on e.departmentId = d.id
) as temp
where temp.salary_rank <= 3;