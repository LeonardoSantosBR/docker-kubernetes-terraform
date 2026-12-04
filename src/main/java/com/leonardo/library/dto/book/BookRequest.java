package com.leonardo.library.dto.book;

import java.math.BigDecimal;

public record BookRequest(String name, String author, BigDecimal base_price) {
}
