package com.iflash.instrument.data;

import java.math.BigDecimal;

public record FinancialInstrumentInitial(String ticker, String name, BigDecimal price) {
}
