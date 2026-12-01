package com.iflash.instrument.data;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Slf4j
public class CsvFileReader {

    public Set<FinancialInstrumentInitial> read(String path) {
        if (path == null || path.isEmpty()) {
            log.error("Empty initial ticker list!");
            return Set.of();
        }
        Set<FinancialInstrumentInitial> companies = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream(path)))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split(",");
                String ticker = parts[1].trim();
                String name = parts[2].trim();
                String price = parts[3].trim();

                companies.add(new FinancialInstrumentInitial(ticker, name, new BigDecimal(price)));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return companies;
    }
}
