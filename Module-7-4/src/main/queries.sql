USE currencies2;

SELECT * FROM currency2;
SELECT * FROM currency2 WHERE abbreviation = 'EUR';
SELECT COUNT(*) FROM currency2;
SELECT * FROM currency2 ORDER BY rate_to_usd DESC LIMIT 1;