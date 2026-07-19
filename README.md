\# URL Shortener API



A backend service that converts long URLs into short, shareable codes and redirects users back to the original URL — built to practice REST API design, JPA persistence, and Spring Boot fundamentals.



\## Features



\- Shorten any valid URL into a unique 6-character code

\- Redirect from a short code to the original URL

\- Persistent storage using MySQL + Spring Data JPA



\## Tech Stack



\- \*\*Language:\*\* Java

\- \*\*Framework:\*\* Spring Boot

\- \*\*Database:\*\* MySQL

\- \*\*ORM:\*\* Spring Data JPA / Hibernate

\- \*\*Testing:\*\* Postman (manual), JUnit (planned)



\## API Endpoints



| Method | Endpoint | Description | Params |

|--------|----------|--------------|--------|

| POST | `/api/shorten` | Creates a short code for a given URL | `originalUrl` (query param) |

| GET | `/api/{shortCode}` | Redirects/returns the original URL | — |



\### Example



\*\*Request:\*\*



POST /api/shorten?originalUrl=https://www.google.com

\*\*Response:\*\*

```json

{

&#x20; "id": 1,

&#x20; "originalUrl": "https://www.google.com",

&#x20; "shortCode": "a1b2c3"

}

```



\*\*Request:\*\*





GET /api/a1b2c3

\*\*Response:\*\*



https://www.google.com

\## Running Locally



1\. Clone the repo

```bash

&#x20;  git clone https://github.com/JasmineChabbra/url-shortener-api.git

&#x20;  cd url-shortener-api

```

2\. Configure your MySQL connection in `src/main/resources/application.properties` (or set `DB\_USERNAME`/`DB\_PASSWORD` environment variables)

3\. Run the app

```bash

&#x20;  ./mvnw spring-boot:run

```

4\. Test using Postman or curl at `http://localhost:8080/api/shorten`



\## Future Improvements



\- Switch `POST /shorten` to accept a JSON request body (`@RequestBody`) instead of a query param

\- Add input validation (reject empty/malformed URLs)

\- Add custom/user-defined short codes

\- Track click analytics per short code

\- Add expiry dates for links

\- Add unit tests with JUnit + Mockito



\## Author



Jasmine — \[GitHub](https://github.com/JasmineChabbra) • \[LinkedIn](https://linkedin.com/in/jasmine)

