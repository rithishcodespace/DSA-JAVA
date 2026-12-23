select 
b.book_id, 
b.title, 
b.author, 
b.genre, 
b.pages, 
max(s.session_rating) - min(s.session_rating) as rating_spread ,
round(avg(case when s.session_rating >= 4 or s.session_rating <= 2 then 1 else 0 end),2) as polarization_score
from books b
join reading_sessions s
on b.book_id = s.book_id
group by b.book_id
having count(b.book_id) >= 5
and polarization_score >= 0.6
and sum(case when s.session_rating >= 4 then 1 else 0 end) >= 1
and sum(case when s.session_rating <= 2 then 1 else 0 end) >= 1
order by polarization_score desc, b.title desc;