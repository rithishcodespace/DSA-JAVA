-- find employees with directly marked 'Y'
select employee_id, department_id from Employee
where primary_flag = 'Y'

union

-- find employees with only one department
select employee_id, department_id from Employee
group by employee_id
having count(*)=1;