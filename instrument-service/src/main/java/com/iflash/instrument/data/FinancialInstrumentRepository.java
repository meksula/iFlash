package com.iflash.instrument.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FinancialInstrumentRepository extends JpaRepository<FinancialInstrumentEntity, Long> {

    @Query("select new com.iflash.instrument.data.FinancialInstrumentInitial(f.ticker, f.name, f.initialPrice) from FinancialInstrumentEntity f order by f.ticker")
    List<FinancialInstrumentInitial> findAllInitialOrderedByTicker();
}
