select 'High Salary' as category, count(*) as accounts_count from Accounts where income > 50000 -- pick high salary
union
select 'Low Salary' as category, count(*) as accounts_count from Accounts where income < 20000 -- pick low salary
union
select 'Average Salary' as category, count(*) as accounts_count from Accounts where income >= 20000 and income <= 50000 -- pick average salary
