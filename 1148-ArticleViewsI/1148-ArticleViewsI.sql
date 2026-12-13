-- Last updated: 12/13/2026, 9:20:21 AM
# Write your MySQL query statement below
SELECT DISTINCT author_id AS id FROM Views
WHERE author_id=viewer_id
ORDER BY id;