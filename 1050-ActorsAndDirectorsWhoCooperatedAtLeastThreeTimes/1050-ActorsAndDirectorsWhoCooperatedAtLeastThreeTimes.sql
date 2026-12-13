-- Last updated: 12/13/2026, 9:21:16 AM
SELECT actor_id,director_id
FROM ActorDirector
GROUP BY actor_id,director_id
HAVING COUNT(*)>=3;