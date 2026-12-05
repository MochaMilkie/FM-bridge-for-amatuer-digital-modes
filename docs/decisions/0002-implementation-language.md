# 0002. Implementation language

**Status:** Open (Java under consideration)

## Context
The hard part is real-time audio, not the language. Garbage collection pauses are a risk in Java, mitigated by careful buffering and the pre-transmit buffer.

## Options
- **Java:** good fit for a Windows application and for the maintainer's skills. No ready-made DMR library found; the network side is a documented UDP protocol that Java can handle. Native code (vocoder) would be wrapped through a helper process or native call.
- **C or C++:** best timing control and where most existing DMR software lives. Steeper build and memory-safety burden.
- **Python:** weakest fit for a long-running, latency-sensitive gateway.

## To resolve
Prototype the audio path and the vocoder integration before committing.
