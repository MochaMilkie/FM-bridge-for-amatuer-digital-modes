# Radio setup (user responsibility)

*Draft. FM-bridge-for-amatuer-digital-modes does not control the physical radio's frequency settings. This page lists what the user configures.*

## What you configure on the radio

- **Receive frequency:** the input frequency your station listens on.
- **Transmit offset and direction:** the radio shifts to the output frequency when it transmits. FM-bridge-for-amatuer-digital-modes does not set this.
- **VOX:** if you use VOX keying, the radio keys from the audio FM-bridge-for-amatuer-digital-modes sends. Tune sensitivity and delay on the radio.
- **Radio timeout timer:** enable the radio's own transmit timeout as an independent safety layer.

## What you configure in FM-bridge-for-amatuer-digital-modes

- Audio input and output devices, and levels.
- Callsign and identification settings (required before transmit is enabled).
- Pre-transmit buffer, VOX activation delay, and hang time.
- **Offset switching delay.** Radios take a moment to shift frequency when keyed, so the start of a transmission is the most likely place to clip. Increase the pre-transmit buffer and pre-trigger timing until the first syllable is reliably preserved.

## Your responsibilities

- Hold the appropriate amateur license and operate within Part 97.
- Make sure the frequencies match what was coordinated, if you coordinate.
- Understand the control operator arrangements for your station.
- Know how to take the station off the air quickly.

See [Compliance](compliance.md).
