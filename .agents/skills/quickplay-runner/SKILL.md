---
name: quickplay-runner
description: "Automates the launch, testing, and runtime monitoring of the NeoForge development client using optimized rapid-boot parameters and direct singleplayer world loading."
---
# Execution Protocols
* **Parameter Injection:** Ensure the runtime task explicitly hooks into the '--username DevPlayer' and '--quickPlaySingleplayer DevWorld' flags configured in the client execution block.
* **Log Scrubbing:** Automatically monitor the active console stream output or logs/debug.log file for 'FATAL', 'ERROR', or FML lifecycle exceptions during the boot sequence.
* **Crash Capture:** If the client crashes or fails to load the world within 60 seconds, terminate the process, extract the specific stack trace snippet, and display it directly to the user for remediation.
