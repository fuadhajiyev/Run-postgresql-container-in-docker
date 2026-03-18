1. Run postgresql container in docker
2. Create card_db database in postgresql
3. Create cards table in database with these columns(id, holder_name, pan, cvv, expiry_date, balance, status --> ACTIVE, BLOCKED, STOLEN)
3. Create springboot project with these dependencies(spring web, lombok, postgresql driver, data jdbc)
4. Implement this APIs' in spring boot app (create card, block card, update card expiry_date, increase balance, unblock card)

how to work :
1 - docker compose-up build                             
2 - docker-compose down -v 
