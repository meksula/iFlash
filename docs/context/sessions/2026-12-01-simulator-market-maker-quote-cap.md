# 2026-12-01: Market makers stop building walls in the simulator

## Problem

Simulator prices only moved sideways (issue #59). Market makers quoted both sides every tick, and
resting orders are never cancelled. As a result, walls of around 1000 shares per side built up within ±1.8%
of the price for almost every instrument, and bot market orders of 1-8 shares could not get through them.

## What was done

A small change in `helpers/trading-simulator`, without order cancellation or a TTL in the engine (those
belong to #26 / #50):

- `MarketMakerNoiseTrader` reads the book side (best first, 100 entries) before quoting and sums the
  resting volume within its quoting band (±`MAX_SPREAD`, 1.8%) around the current price.
- It places the BID or ASK quote only when that side holds less than `MAX_BAND_VOLUME` (50) shares.
  Orders outside the band do not count, so old walls left behind after a move do not block quoting.
- Order flow is still symmetric. Direction is left to the news service (#30).

## Verification

- The simulator compiles (`mvn package`). Ran it for 10 minutes against the local stack, which already
  had walls from earlier runs. No errors in the log.
- Resting volume across all instruments fell from 159k to 102k shares. The median in-band volume
  fell from 1163 to 659 (BID) and from 983 to 88 (ASK), and kept falling.
- `V` moved within 347-356 (about 2.6%) in 10 minutes. Before, it stayed in about ±1% for hours. Over
  the 10 minutes the biggest moves were MA +6.0%, C +4.7% and PYPL -1.8%.
- Not checked on a fresh book (matching engine not restarted) or over hours.

## Notes

- Walls that already exist stay in the in-memory book until takers eat them or the matching engine
  restarts. A restart gives a clean book right away.
- One extra order book request per quote side (about 30 extra requests per second through the gateway).
