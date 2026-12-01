# 2026-12-01: Instrument icons and names in the Angular broker UI

## What was done

Follow-up to `2026-12-01-instrument-icons-and-names.md`, which added icons and names only to the
legacy Thymeleaf UI. The Angular SPA (`broker-platform-ui`, :4200) now shows them too.

- broker-platform backend:
  - `IflashApiClient.instrumentNames()` - one call to `GET /api/v1/instrument`, ticker -> name map
    (instruments without a name are skipped). `listInstruments()` reuses the same request.
  - `InstrumentQuote` has `name`; `GET /api/dashboard` fills it for favourites.
  - `Holding` has `name`; `PortfolioService.holdings()` fills it. If the name lookup fails, holdings
    are returned without names (same as the price fallback).
  - `WebConfig`: `/img/**` is excluded from the session `AuthInterceptor`, so the SPA (JWT, no
    session) can load the icons.
- broker-platform-ui:
  - `proxy.conf.json` proxies `/img` to :8090, so icons stay in one place
    (`helpers/broker-platform/src/main/resources/static/img/instruments`).
  - Dashboard favourites and portfolio: the coin placeholder is replaced by the ticker icon, the Name
    column shows the company name and sorts by it.
  - Instruments page: icon next to the ticker and a new Name column.
  - A missing icon file removes the `<img>`, so only the ticker is shown.

## Verification

- `./mvnw test` in broker-platform passes; `ng build` passes.
- Ran the new build on :8091 with an extra `ng serve` on :4201: `/api/dashboard`, `/api/portfolio`
  and `/api/instruments` return names, `/img/instruments/AAPL.png` is served through the proxy.
  The page itself was not checked in a browser.

## Notes

- A running `ng serve` must be restarted to pick up the new `/img` proxy entry.
- Not changed: trade history and the instrument detail page still show only the ticker.
