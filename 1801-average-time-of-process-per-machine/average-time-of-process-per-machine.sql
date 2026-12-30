SELECT 
a1.machine_id,
ROUND(
SUM(
    CASE
    WHEN a1.activity_type = 'start' AND a2.activity_type = 'end' THEN a2.timestamp  - a1.timestamp 
    ELSE 0
    END
)/(SELECT COUNT(DISTINCT a3.process_id) FROM Activity a3 WHERE a3.machine_id = a1.machine_id)
,3) As processing_time
FROM Activity a1 JOIN Activity a2
ON a1.machine_id = a2.machine_id AND a1.process_id = a2.process_id
GROUP BY a1.machine_id;