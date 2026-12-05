# Roadmap

*Draft, December 2026. Scope is release 1.0 (DMR to FM). Milestone numbering matches the development sequence.*

## Milestones

### M1. Foundation and audio engine
Standalone Windows application, audio device management, internal audio routing and level management, and the two primary monitors (Radio RX, Radio TX output).

### M2. Radio interfaces and PTT
Configurable VOX and direct PTT, activation and release delays, hang time, PTT state monitoring, configurable pre-transmit buffering, optional pre-trigger tone, and adjustable delay to cover the radio's offset switching time.

### M3. DMR and FM integration
Reliable bidirectional audio. The system always knows which direction traffic is traveling, with feedback and false-trigger protection.

### M4. Identification and safety
- Voice ID and CW ID (CW capped at 20 WPM), with a scheduler that tracks deadlines independent of traffic.
- Channel-transition inhibit (default 500 ms, configurable).
- Transmit watchdog and silent-transmit recovery (silence threshold initially about 60 seconds).
- Receive watchdog and reconnection.
- Remote disable and activity logging, driven by the compliance requirements.

### M5. DTMF and talkgroup control
Variable-length commands ending in `#`, configurable definitions, arbitrary talkgroup selection, presets, disconnect, timeout, invalid-command handling, cooldown, DTMF filtering from audio forwarded to DMR, and execution after the incoming FM transmission ends.

### M6. Talkgroup information and announcements
User-assigned names, BrandMeister names, spoken confirmations for connects, disconnects, and failures.

### M7. Stability and release
Long-duration testing, fault recovery, audio quality, installer, and user documentation including radio setup and licensing responsibility.

## Identification behavior

| Operating condition | Required behavior |
| --- | --- |
| No traffic | Voice ID |
| DMR to FM active | CW ID underneath DMR audio |
| FM to DMR active | Wait until transmission ends |
| Voice ID interrupted by FM to DMR | Resume identification after transmission |
| Voice ID interrupted by DMR to FM | Use CW identification underneath audio |

## Backlog (after 1.0)

| Feature | Status |
| --- | --- |
| P25 support | Planned |
| NXDN support | Planned |
| D-STAR / YSF support | Planned |
| DTMF digital mode switching | Planned |
| Spoken digital mode announcements | Planned |
| External hardware PTT watchdog | Planned |
| Additional DTMF station controls | Potential |
| Multiple simultaneous talkgroups | Not currently planned |

## Open items blocking or shaping 1.0

See [decisions](decisions/README.md). The main ones: station classification, implementation language, vocoder approach and licensing, project license, watchdog thresholds, and final DTMF assignments.
