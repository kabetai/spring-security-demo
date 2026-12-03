# JSON Web Token as Bearer token for Spring Boot Spring Security Authentication

https://stytch.com/blog/jwts-vs-sessions-which-is-right-for-you/

## JWT debugger

https://www.jwt.io/introduction#what-is-json-web-token

## Additional dependencies

https://github.com/jwtk/jjwt latest

## Additional properties

```application.properties
# Your secret key for signing tokens goes here
jwt.secret=yW3vis8J9gNcYuMZzuIb8wr3DIk4zniDopj6LeunIMcv
# Token expiration goes here - in miliseconds
jwt.expiration=3600000
```

According to the JWT specification, the key size for HS256 (HMAC with SHA-256) must be at least 256 bits (32 bytes) long and should contain only letters and numbers.

For development purposes only: https://randomkeygen.com/hmac-key

## JWT Token has three parts

- header -> metadata
- payload -> claims
- signature -> well, signature :D

## Downsides of JWT

Once issued and signed JWT cannot be changed or easily revoked until its expiration.
Especially tricky when JWT is used for role-based authorization.
As in contrived example of exrates application: user with role admin cannot be demoted until their current token expires.

# Non JWT security consideration

REST endpoints are not form input fields, but still can get XSS attacked.
If the endpoint is used to save some data to DB, and the clients data is permitted as is, it still can do Stored XSS, by saving some malicious content, that will then be retrieved and displayed.

## Testing:

https://www.softwaretestinghelp.com/cross-site-scripting-xss-attack-test/

## OWASP Sanitizer

https://owasp.org/projects/java-html-sanitizer
https://github.com/OWASP/java-html-sanitizer

## Does REST API require CSRF protection?

https://www.baeldung.com/csrf-stateless-rest-api
