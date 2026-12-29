WITH t1 AS (
    SELECT 
    s.user_id,
    c.action
    FROM Signups s LEFT JOIN Confirmations c 
    ON s.user_id = c.user_id
),
t2 AS(
    SELECT
    user_id,
    SUM(
        CASE
        WHEN action = 'confirmed' THEN 1 
        ELSE 0
        END
    ) AS cfm_cnt,
    COUNT(user_id) total_cnt
    FROM t1 
    GROUP BY user_id
)

SELECT 
user_id,
ROUND(cfm_cnt/total_cnt,2) AS confirmation_rate
FROM t2;