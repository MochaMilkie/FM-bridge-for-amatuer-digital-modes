# FM-bridge-for-amatuer-digital-modes

**An all-in-one digital-to-FM radio gateway for amateur radio.**

FM-bridge-for-amatuer-digital-modes is a standalone Windows application that links digital voice networks to analog FM radio. It integrates digital voice, FM audio handling, station identification, audio management, and DTMF remote control in a single self-contained program.

> **Status: planning.** Nothing here is released yet. The docs describe intended behavior and open decisions.

## Goals for 1.0

- **DMR to FM and FM to DMR** audio linking.
- **Self-contained audio.** No VoiceMeeter, no VB-CABLE or other virtual audio cables, no separate digital client applications.
- **Flexible keying.** VOX or direct PTT, with pre-transmit buffering so the start of speech isn't clipped.
- **Station identification.** Prerecorded voice ID plus built-in CW ID that can run underneath active audio.
- **DTMF control.** Variable-length, `#`-terminated commands for talkgroup selection, presets, and disconnect.
- **Spoken announcements.** Talkgroup changes announced over FM using your name, then the BrandMeister name, then the number.
- **Safety.** Channel-transition inhibit, transmit watchdog, silent-transmit recovery, and receive recovery.

Later versions are planned to add P25, NXDN, D-STAR, and YSF.

## Design principles

1. **All-in-one:** no external audio routers or separate digital clients.
2. **Simple operation:** configure, launch, operate.
3. **Reliable linking:** both directions behave predictably.
4. **Safe transmission:** a frozen application must never hold a transmitter keyed.
5. **Expandable architecture:** new digital modes are additions, not rewrites.

## Documentation

| Document | Purpose |
| --- | --- |
| [Roadmap](docs/roadmap.md) | Milestones, scope, and backlog |
| [Architecture](docs/architecture.md) | Behavior-level design of the main components |
| [Compliance](docs/compliance.md) | FCC Part 97 considerations and derived requirements |
| [Radio setup](docs/user-radio-setup.md) | What users configure on their own radio |
| [DTMF commands](docs/dtmf-commands.md) | Proposed command set |
| [Decisions](docs/decisions/README.md) | Open and settled design decisions |
| [Contributing](CONTRIBUTING.md) | How to help |

## Important notice

FM-bridge-for-amatuer-digital-modes is intended for licensed amateur radio operators. The operator is responsible for holding the proper license, operating the station within the rules, radio configuration, and any frequency coordination. Nothing in this project is legal advice. See [Compliance](docs/compliance.md).

## License

Not yet chosen. See [decision 0004](docs/decisions/0004-license.md).
