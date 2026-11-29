# Web application and REST endpoint security demonstration

with Spring Boot, Spring Security and OAuth, on examples of currency conversion application.

## References

Basically, everything here https://cheatsheetseries.owasp.org/index.html is worth studying,
but there are several, more general topics that are a good start.

### OWASP REST security

https://cheatsheetseries.owasp.org/cheatsheets/REST_Security_Cheat_Sheet.html
any kind modular application or backend+frontend pair would need some kind of communication between the business logic/data part and presentation part.
Very often that goes through REST. Very often the architecture assumes intra-application communication is safe by default. Which of itself is not very safe assumption.

### OWASP Web Applications

https://cheatsheetseries.owasp.org/cheatsheets/Web_Frontend_Security_Cheat_Sheet.html
only the frontend part.

### OWASP Microfrontends

https://cheatsheetseries.owasp.org/cheatsheets/Micro_Frontend_Security_Cheat_Sheet.html
https://martinfowler.com/articles/micro-frontends.html
Microservices are splitting backend monoliths, microfrontends are splitting frontend monoliths

### OWASP Microservices

https://cheatsheetseries.owasp.org/cheatsheets/Microservices_Security_Cheat_Sheet.html
specifically for microservices

### Bot management and Anti-automation cheatsheet

https://cheatsheetseries.owasp.org/cheatsheets/Bot_Management_and_Anti-Automation_Cheat_Sheet.html
Defence guidelines against unwanted automated traffic.

Good explanation of different types of attacks on Web applications in general.
https://developer.mozilla.org/en-US/docs/Web/Security/Attacks

## Problem space:

DCC or direct currency conversion is a service available wherever payments with physical card present are available. It allows the buyer to be charged in currency of their own card for purchases in different currency.

A contrived example to showcase Spring Security role based authorization would be:

- only users with role EU can ask for rate of conversion from their currency to Euro and the other way around
- administrator can ask for anything
- only user with role merchant can set list of accepted currency pairs
- any authenticated user can ask merchant for their list of accepted currency pairs
- only https traffic is accepted
