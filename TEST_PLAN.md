# Test plan: online shop

## Goal
Check that a customer can log in, find a product and buy it, and that the screen, the API and the database agree.

## Application under test
[OWASP Juice Shop](https://owasp.org/www-project-juice-shop/) v20.5.0, a practice shop, run locally in Docker.

## In scope
Login, product search, basket, checkout, on Chrome and Firefox.
## Out of scope (for now)
Speed, accessibility and security testing.

## Test cases
| ID | Test case | Expected result | Checked at |
|----|-----------|-----------------|------------|
| TC01 | Log in with a valid account | Product list opens; user stored once | Screen, database |
| TC02 | Log in with a wrong password, wrong letter case, or an injection attempt | "Invalid email or password." | Screen |
| TC03 | Search for apple, banana, lemon | Matching products are listed | Screen |
| TC04 | Add a product and complete checkout | Order contains the product; basket is emptied | Screen, API, database |
| TC05 | Try each refused password from the data file | Every one is refused | API |
| TC06 | Log in after the login button is renamed | Backup locator is used and reported | Screen |

## Risks
| Risk | How it is handled |
|------|-------------------|
| Pop-up messages cover buttons | Clicks are retried until the button is free |
| Tests affect each other | Each test creates its own customer |
| A new shop version changes pages | The version is pinned |
