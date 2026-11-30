select round(sum(tiv_2016),2) as tiv_2016 from Insurance
where tiv_2015 in 
(   -- (condition 1) tiv_2015 should appear atleast 2 times
    select tiv_2015 from Insurance
    group by tiv_2015
    having count(*) >= 2
)
and
(lat, lon) in
(   -- (condition 2) lat and long should be unique
    select lat,lon from Insurance
    group by lat, lon
    having count(*) = 1
)