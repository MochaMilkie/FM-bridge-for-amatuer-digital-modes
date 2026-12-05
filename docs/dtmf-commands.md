# DTMF commands (proposed)

*Draft. Assignments below are examples and are not finalized. The final command set will be published, since obscured commands are not permitted.*

## Format

Variable-length commands terminated by `#`. Commands run after the incoming FM transmission finishes. Recognized DTMF tones are filtered from audio forwarded to DMR.

| Command | Action |
| --- | --- |
| `*91#` | Connect to talkgroup 91 |
| `*4000#` | Disconnect from current talkgroup |
| `*1234567#` | Connect to a seven-digit talkgroup |
| `#01#` | Load preset 01 |

## Behavior

- Multiple command prefixes.
- Command timeout if the terminator never arrives.
- Invalid commands are rejected and announced.
- Command cooldown to prevent repeats.
- Command definitions are configurable.

## Future

Digital mode switching, additional remote configuration, and additional station controls.
