package com.example.demo.security;

import java.io.IOException;

import org.springframework.security.authentication.ott.OneTimeToken;
import org.springframework.security.web.authentication.ott.OneTimeTokenGenerationSuccessHandler;
import org.springframework.security.web.authentication.ott.RedirectOneTimeTokenGenerationSuccessHandler;
import org.springframework.security.web.util.UrlUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OTTGenerationSuccessHandler implements OneTimeTokenGenerationSuccessHandler {

  private final MailSender mailSender;
  private final OneTimeTokenGenerationSuccessHandler redirectHandler = new RedirectOneTimeTokenGenerationSuccessHandler(
      "/ott/sent");

  public OTTGenerationSuccessHandler(MailSender mailSender) {
    this.mailSender = mailSender;
  }

  @Override
  public void handle(HttpServletRequest request, HttpServletResponse response, OneTimeToken oneTimeToken)
      throws IOException, ServletException {
    UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(UrlUtils.buildFullRequestUrl(request))
        .replacePath(request.getContextPath())
        .replaceQuery(null)
        .fragment(null)
        .path("/login/ott")
        .queryParam("token", oneTimeToken.getTokenValue());
    String magicLink = builder.toUriString();
    String email = getUserEmail(oneTimeToken.getUsername());
    SimpleMailMessage message = new SimpleMailMessage();
    message.setTo(email);
    message.setSubject("Magic Link to log into Exrates");
    message.setText("Click on the link to login " + magicLink);
    this.mailSender.send(message);
    this.redirectHandler.handle(request, response, oneTimeToken);

  }

  private String getUserEmail(String username) {
    // put test email here
    return "";
  }
}
