# Compliance (FCC Part 97)

*Draft planning summary, not legal advice. Verify against the current text of 47 CFR Part 97 and consult a frequency coordinator or ARRL regulatory staff before deployment.*

## 1. Scope and assumptions

- FM-bridge-for-amatuer-digital-modes is for licensed amateur operators in the United States under 47 CFR Part 97.
- The FM side is an amateur station. The DMR side connects to amateur digital voice networks.
- The software should make compliant operation easy, but the station licensee and control operator remain responsible.

## 2. Station classification (open decision)

Because the gateway automatically retransmits other amateur stations, it must be licensed and operated as a station type allowed to do so. Two candidates:

**Repeater station (97.205)**
- May be automatically controlled.
- Limiting use to certain user stations is permissible.
- The control operator is not accountable for violating communications that the repeater inadvertently retransmits.
- Limited to the 10 m and shorter bands, with some segments excluded.

**Auxiliary station (97.201)**
- Built for point-to-point communications within a system of cooperating amateur stations.
- May be automatically controlled.
- Limited to the 2 m and shorter bands, with some segments excluded.
- No equivalent liability shield.

**Current leaning:** repeater. See [decision 0001](decisions/0001-station-classification.md).

## 3. Frequency coordination

- The rules reviewed show no separate FCC registration step for a repeater.
- Coordination is voluntary but advisable. If a coordinated and an uncoordinated station interfere, the uncoordinated station carries primary responsibility for resolving it.
- In Louisiana the coordinator is the Louisiana Council of Amateur Radio Clubs (LCARC). Other regions have their own coordinators.
- Reference deployment: split-frequency. The user's radio receives on an input frequency and transmits on an offset output frequency.

## 4. Station identification (97.119)

- Identify at the end of each communication and at least every 10 minutes during one.
- CW from an automatic device used only for identification must not exceed 20 words per minute.
- Phone identification must be in English.

## 5. Control and automatic operation (97.109)

- Automatic control must cease on FCC notification of improper transmission or harmful interference.
- FM-bridge-for-amatuer-digital-modes needs a remote disable and a documented off-air procedure.
- In remote-controlled configurations, a failed control link must limit transmission to no more than 3 minutes.

## 6. Prohibited content (97.113)

- No encoding intended to obscure meaning, so the DTMF command set is published.
- No music, broadcasting, or communications for hire.
- Only amateur-originated audio may be bridged.
- No false or deceptive identification.

## 7. Third-party and international traffic (97.115, 97.117)

- Third-party communications are not allowed under automatic control, except for data modes.
- International communications are limited to those incidental to the amateur service and remarks of a personal character.
- DMR networks span many countries, so user-facing documentation must explain this.

## 8. Software requirements derived from compliance

- Mandatory callsign configuration before transmit is enabled.
- CW ID capped at 20 WPM.
- ID deadline enforcement independent of traffic.
- Remote disable and a documented off-air procedure.
- Transmit watchdog with a hard maximum duration.
- Published DTMF commands, with no hidden commands.
- Optional talkgroup blocklist and operator mute.
- Logging of connections, identifications, and transmissions.

## 9. Open questions

- Final station classification.
- Whether LCARC (or the relevant coordinator) treats a split-offset gateway as a repeater, and what it requires for a closed private installation.
- Whether a private single-user installation needs repeater licensing treatment.
- BrandMeister terms of use for gateway devices.
- Whether the hardware PTT failsafe should be required rather than optional.
