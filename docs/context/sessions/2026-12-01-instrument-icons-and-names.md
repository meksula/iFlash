# 2026-12-01: Instrument icons and full names in broker-platform

## What was done

First slice of issue #57: broker-platform shows a logo next to every ticker and the full company
name in the Instruments table. Sectors, descriptions, the logo endpoint and seed cleanup are not
part of this change.

- instrument-service: the `name` column of `csv/initial-test-companies.csv` is no longer dropped.
  `FinancialInstrumentInitial`, `FinancialInstrumentEntity` (new nullable `name` column, added by
  `ddl-auto: update`) and `GET /api/v1/instrument` (`FinancialInstrumentInfo`) now carry it.
- `FinancialInstrumentDataLoader` also sets `name` on instruments that already exist in the
  database, so an existing local database gets names on the next restart. The unused
  `findAllTickers()` query was removed.
- CSV: PFE was named "Pharmaceuticals Inc.", now "Pfizer Inc.".
- broker-platform: `InstrumentReferenceDto` and `InstrumentDto` have `name`; the Instruments table
  has a Name column. The dashboard builds favourites without a name (`null`), as before it had no name.
- broker-platform: 56 icons (64x64 PNG, transparent, made for a dark background) in
  `static/img/instruments/{TICKER}.png`, shown through the `fragments :: tickerLabel(ticker)`
  fragment on the instrument list, instrument page header, dashboard favourites, portfolio holdings
  and trade history. A missing file removes the `<img>`, so only the ticker is shown.

## Icons

- Source: github.com/nvstly/icons (no licence in that repository). PSA had no logo and got a
  generated monogram; SPG was recoloured from black to light. WBD is included for the later
  replacement of DISCA/DISCK.
- The logos are trademarks of their owners and are now committed to a public repository, as decided
  by the owner. #57 asks to record this decision; no ADR was written yet.

## Verification

- Not built in this session: the sandbox could not reach Maven Central. Changes were reviewed by
  diff; `helpers/trading-simulator` ignores unknown JSON fields, so the new `name` field does not break it.

## Known, not fixed

- `EQIX` price in the CSV is `1,000.00`; `split(",")` reads it as `1`.
- CSV duplicates and the delisted DISCA/DISCK remain (#57 scope).
