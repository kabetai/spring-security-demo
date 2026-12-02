package com.example.demo.security;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.owasp.html.PolicyFactory;
import org.owasp.html.Sanitizers;

@RestController
public class SecureEndpointController {

  private final PolicyFactory policy = Sanitizers.FORMATTING.and(Sanitizers.LINKS);

  @PostMapping("/api/secured")
  public ResponseEntity<String> postMethodName(@RequestBody String entity) {
    // Carefull here with unsanitized data coming from client
    // Better sanitize now than be sorry later ;)
    String sanitizedEntity = policy.sanitize(entity);

    return ResponseEntity.ok("Hello from secured endpoint. Your request body was: " + sanitizedEntity);
  }

}
