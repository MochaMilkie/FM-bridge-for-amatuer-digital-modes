# Architecture (behavior level)

*Draft. This describes what each component must do, not how it is implemented. The implementation language is undecided (see [decision 0002](decisions/0002-implementation-language.md)).*

## Components

| Component | Responsibility |
| --- | --- |
| **Audio engine** | Capture and playback on configured devices, internal routing, level management, monitors for Radio RX and Radio TX output |
| **PTT / VOX controller** | Keys the radio via VOX or direct PTT; applies activation delay, release delay, and hang time; manages the pre-transmit buffer and pre-trigger tone |
| **DMR network client** | Connects to the DMR network, handles talkgroup join and leave, sends and receives voice frames |
| **Vocoder layer** | Encodes FM audio for DMR and decodes DMR audio for FM (see [decision 0003](decisions/0003-vocoder.md)) |
| **Direction arbiter** | Tracks whether traffic is DMR to FM, FM to DMR, or idle, and prevents conflicts and feedback |
| **Transition inhibit** | Blocks digital-side keying for a configurable window (default 500 ms) after talkgroup or session changes |
| **ID scheduler** | Owns identification deadlines independent of traffic; chooses voice or CW per the behavior table in the roadmap |
| **DTMF decoder and command parser** | Decodes tones on FM receive audio, filters them from audio sent to DMR, parses variable-length commands, runs them after the transmission ends |
| **Talkgroup manager** | Local names, network-provided names, and spoken announcements |
| **Watchdogs** | Transmit watchdog, silent-transmit recovery, and receive recovery |
| **Logging and remote disable** | Records connections, identifications, and transmissions; provides a way to take the station off the air |

## Key behaviors

- **Direction awareness.** Exactly one direction is active at a time, and the arbiter decides what happens when both sides have audio.
- **Never hold a key.** Every transmit path ends at the watchdog. A hard maximum transmit duration applies, and the radio's own timeout is an independent second layer.
- **Preserve the first syllable.** The pre-transmit buffer and delays are configurable to cover VOX opening and the radio's frequency-switch time.
- **Extensible protocols.** The DMR client and vocoder sit behind interfaces so another digital mode can be added without reworking the audio engine, arbiter, or scheduler.

## Out of scope for 1.0

Physical radio control, multiple simultaneous talkgroups, and any digital mode other than DMR.
