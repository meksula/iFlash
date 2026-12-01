# 2026-12-02 — Broker UI restyle to slate panels with a blue accent

## What changed

Angular SPA (`helpers/broker-platform/broker-platform-ui`), styles only. Layout and features are the same.
The look follows a reference dashboard image Karol shared: rounded raised panels on a slate-navy page,
a single blue accent, grey uppercase column labels, roomier rows.

- `styles.scss`: new tokens. The page is lighter slate-navy, panels are `--surface` with `--radius: 4px` and a
  soft `--shadow`. The orange `--flame-*`/`--amber-400` tokens are replaced by `--accent-*` (blue `#3d9bf5`).
  `--rule` and `--glow` are removed.
- Panels, cards, stats and the account dropdown lost the 3px top rule. They are rounded instead.
  Panel headers are a lighter strip with a 14px semibold title (no longer uppercase).
- Masthead: the orange bottom border is now a hairline. The active nav tab and the open account menu
  show a 2px blue underline.
- Buttons: the default `.btn` is filled (`--surface-2`). `.btn-primary`, links, focus rings and the avatar hover are blue.
  The favourite star is gold.
- Dashboard tables: 32/34px rows, tickers in blue, and the selected row has a blue left bar on a light blue tint.
  Lots sit on a darker background.
- Chart intervals: text buttons, with a blue tint on the active one. Candle chart: no vertical grid lines,
  and a blue crosshair with blue labels. The instrument page's area chart is now blue (it was orange).
- Order dialog, confirm dialog and login use rounded corners. The login glow is blue.
  Buy/Sell stay green/red, and the confirm dialog keeps its red top rule.

## Decisions (Karol, this session)
- Blue accent like the reference. Only the iF logo keeps the brand orange (the SVGs in `public/` are unchanged).
- Styles only. The reference's top strip of ticker cards was not added.

## Verification
- `ng build` passes.
- Not checked in a browser. The Chrome extension was not connected, and Playwright's headless shell is missing
  `libnss3` (installing it needs sudo).

## Notes
- `2026-11-26-broker-dashboard-redesign.md` describes the orange accent and the 3px top rules. Both are now out of date.
- `favicon.svg` still has the old darker navy (`#0b1322`) background.
