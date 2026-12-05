# 0003. Vocoder approach and licensing

**Status:** Open

## Context
DMR voice uses the AMBE+2 vocoder. FM-bridge-for-amatuer-digital-modes must encode (FM to DMR) and decode (DMR to FM).

## Findings so far
- Open-source implementations exist. mbelib is a decoder. A newer C library, xombe, claims encode and decode for AMBE 2400 and AMBE+2 (not yet evaluated for quality).
- AMBE+2 is patent-encumbered, and use of the AMBE standard requires a license from the rights holder, whose software licensing terms are not published. Re-implementing it in another language does not change the patent situation.
- Hardware vocoder chips or USB sticks are an alternative but cut against the all-in-one goal.

## Options
- Wrap an open-source C library from a Java application via helper process or native call.
- License a commercial vocoder.
- Require a hardware vocoder device.

## To resolve
Evaluate quality and legal exposure. Get legal advice before any commercial distribution.
