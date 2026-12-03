package com.example.demo.conversion;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.bind.annotation.PathVariable;

interface ConversionService {

  @GetExchange("exchange/{fromCurrency}/{toCurrency}/{amount}")
  String convertToCurrency(@PathVariable String fromCurrency, @PathVariable String toCurrency,
      @PathVariable long amount);

}
