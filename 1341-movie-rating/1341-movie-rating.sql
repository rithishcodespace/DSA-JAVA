-- user who rated greatest number of movies
( select u.name as results from Users u
left join MovieRating r
on u.user_id = r.user_id
group by u.user_id
order by count(r.movie_id) desc, name asc
limit 1 )

union all

-- movie with highest avg rating in feb 2020
( select m.title as results from Movies m
left join MovieRating mr
on m.movie_id = mr.movie_id
where mr.created_at between '2020-02-01' and '2020-02-29'
group by m.movie_id
order by avg(mr.rating) desc, m.title asc
limit 1 )
