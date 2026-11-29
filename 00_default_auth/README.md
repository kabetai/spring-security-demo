"Spring Boot automatically adds Spring Security which requires all requests be authenticated. It also generates a user with a randomly generated password that is logged to the console which can be used to authenticate using form or basic authentication."

source: https://docs.spring.io/spring-security/reference/reactive/getting-started.html

user: user
password: can be found printed out in logs

2026-11-29T09:26:39.677+01:00 WARN 34993 --- [demo] [main] .s.a.UserDetailsServiceAutoConfiguration :

Using generated security password: a87acdaf-28df-4635-8a11-180e48cda964

This generated password is for development use only. Your security configuration must be updated before running your application in production.
