package com.example.demo;

import java.time.LocalDate;
import java.math.BigDecimal;

record CurrencyPair(String base, String quote, LocalDate date, BigDecimal rate) { }
