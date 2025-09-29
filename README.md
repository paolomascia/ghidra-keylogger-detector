# Ghidra Keylogger Detector

<div align="center">

![Ghidra Logo](https://img.shields.io/badge/Ghidra-10.0%2B-red?style=for-the-badge&logo=ghidra)
![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)
![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20Linux%20%7C%20macOS-lightgrey?style=for-the-badge)

**A powerful Ghidra plugin for detecting keylogger patterns in Windows executables through static analysis**

[Features](#-features) • [Installation](#-installation) • [Usage](#-usage) • [Examples](#-examples) • [Contributing](#-contributing) • [Documentation](#-documentation)

</div>

---

## Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [How It Works](#-how-it-works)
- [Installation](#-installation)
- [Usage](#-usage)
- [Examples](#-examples)
- [Detection Patterns](#-detection-patterns)
- [Output Interpretation](#-output-interpretation)
- [Limitations](#-limitations)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)
- [Documentation](#-documentation)
- [License](#-license)
- [Disclaimer](#-disclaimer)
- [Acknowledgments](#-acknowledgments)

---

## Overview

**Ghidra Keylogger Detector** is a specialized plugin designed for security researchers and reverse engineers to identify potential keylogger behavior in Windows executables. Using advanced static analysis techniques, it searches for suspicious API calls, constants, and patterns commonly associated with keyboard monitoring malware.

### Why Use This Tool?

-  **Targeted Detection**: Specifically designed to identify keylogger patterns
-  **Fast Analysis**: Static analysis provides quick results without execution
-  **Safe**: No need to execute potentially malicious code
-  **Detailed Reports**: Comprehensive output with severity classification
-  **Extensible**: Easy to add new detection patterns
-  **Open Source**: Free to use and modify

---

## Features

### Comprehensive Detection

#### Suspicious API Detection
Identifies calls to Windows APIs commonly used by keyloggers:

** Keyboard Hooks**
- `SetWindowsHookExA/W` - Install global keyboard hooks
- `RegisterRawInputDevices` - Register for low-level input

** Key State Monitoring**
- `GetAsyncKeyState` - Poll key states asynchronously
- `GetKeyState` - Query current key state
- `GetKeyboardState` - Get state of all keys

** Key Processing**
- `GetKeyNameTextA/W` - Convert key codes to text
- `MapVirtualKeyA/W` - Map between key code types
- `ToAscii` / `ToUnicode` - Convert virtual keys to characters

** Data Logging**
- `CreateFileA/W`, `WriteFile` - File operations
- `fopen`, `fwrite`, `fprintf` - C runtime file I/O

** Data Exfiltration**
- `send`, `sendto`, `WSASend` - Network transmission
- `InternetOpenA/W`, `HttpSendRequestA/W` - HTTP communications

** Persistence**
- `RegSetValueExA/W` - Registry modifications
- `RegCreateKeyExA/W` - Registry key creation

#### Constant Analysis
Detects keyboard-related constants in code:
- `0x0D` - WH_KEYBOARD_LL (low-level keyboard hook)
- `0x02` - WH_KEYBOARD (standard keyboard hook)
- `0x100` - WM_KEYDOWN (key press message)
- `0x101` - WM_KEYUP (key release message)
- `0x104` - WM_SYSKEYDOWN (system key press)
- `0x105` - WM_SYSKEYUP (system key release)

#### String Analysis
Searches for suspicious keywords:
- "keyboard", "keylog", "hook"
- "capture", "pressed", "input"
- ".log", "keystrokes"

###  Intelligent Classification

**Three-tier severity system:**

| Severity | Description | Examples |
|----------|-------------|----------|
|  **HIGH** | Direct keyboard monitoring | `SetWindowsHookEx`, `GetAsyncKeyState` |
|  **MEDIUM** | Supporting functions | `ToUnicode`, `MapVirtualKey` |
|  **LOW** | Generic indicators | Suspicious strings, file operations |

###  Comprehensive Reporting

- **Pattern Count**: Total number of suspicious patterns detected
- **Severity Breakdown**: Count by HIGH/MEDIUM/LOW severity
- **Address Tracking**: Exact locations of all findings
- **Risk Assessment**: Overall evaluation of keylogger likelihood
- **Actionable Recommendations**: Guidance based on findings

---

##  How It Works

```
┌─────────────────────────────────────────────────────────────┐
│                    Load Binary in Ghidra                    │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│              Phase 1: API Call Detection                    │
│  • Search symbol table for suspicious APIs                  │
│  • Find all cross-references to these APIs                  │
│  • Classify severity based on API type                      │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│             Phase 2: Constant Analysis                      │
│  • Scan all instructions for operands                       │
│  • Match against known keyboard-related constants           │
│  • Record locations of suspicious values                    │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│              Phase 3: String Analysis                       │
│  • Iterate through defined data segments                    │
│  • Search for suspicious keywords                           │
│  • Flag strings indicating logging behavior                 │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────────────┐
│           Phase 4: Report Generation                        │
│  • Aggregate all findings                                   │
│  • Calculate severity distribution                          │
│  • Generate risk assessment                                 │
│  • Output comprehensive report                              │
└─────────────────────────────────────────────────────────────┘
```

---

##  Installation

### Prerequisites

- **Ghidra** 10.0 or higher
- **Java JDK** 17 or higher
- **Git** (optional, for cloning)

### Quick Install

#### Linux / macOS

```bash
# Clone the repository
git clone https://github.com/paolomascia/ghidra-keylogger-detector.git

# Copy to Ghidra scripts directory
cp ghidra-keylogger-detector/KeyloggerDetectorPlugin.java ~/ghidra_scripts/
```

#### Windows

```cmd
# Clone the repository
git clone https://github.com/paolomascia/ghidra-keylogger-detector.git

# Copy to Ghidra scripts directory
copy ghidra-keylogger-detector\KeyloggerDetectorPlugin.java %USERPROFILE%\ghidra_scripts\
```

### Alternative: Manual Download

1. Download [KeyloggerDetectorPlugin.java](KeyloggerDetectorPlugin.java)
2. Copy to your Ghidra scripts directory:
   - **Windows**: `%USERPROFILE%\ghidra_scripts\`
   - **Linux/macOS**: `~/ghidra_scripts/`

### Verify Installation

1. Launch Ghidra
2. Open **Script Manager** (Window → Script Manager)
3. Search for "keylogger"
4. You should see **KeyloggerDetectorPlugin.java** listed

**For detailed installation instructions**, see [INSTALLATION.md](INSTALLATION.md)

---

## Usage

### Basic Usage

1. **Load your target binary** in Ghidra
2. **Wait for auto-analysis** to complete
3. Open **Script Manager** (Window → Script Manager)
4. Search for "**KeyloggerDetector**"
5. **Double-click** or press **Run**
6. View results in the **Console** window

### Quick Access Options

#### Keyboard Shortcut
1. Right-click the script in Script Manager
2. Select **"Assign Key Binding"**
3. Set your preferred shortcut (e.g., `Ctrl+Shift+K`)

#### Toolbar Button
1. Right-click the script
2. Select **"Add to Tool"**
3. Access from toolbar

#### Menu Access
The plugin automatically appears in:
**Analysis → Detect Keylogger Patterns**

---

## Examples

### Example 1: Clean Application

```
=== Ghidra Keylogger Detector ===

Analyzing program for keylogger patterns...

[1] Searching for suspicious APIs...

[2] Searching for constants and patterns...

[3] Analyzing suspicious strings...

=== FINAL REPORT ===

Patterns detected: 0
  HIGH severity:   0
  MEDIUM severity: 0
  LOW severity:    0

✓ No significant keylogger patterns detected.

=== END OF ANALYSIS ===
```

**Interpretation**: No suspicious behavior found.

---

### Example 2: Suspected Keylogger

```
=== Ghidra Keylogger Detector ===

Analyzing program for keylogger patterns...

[1] Searching for suspicious APIs...
  [HIGH] SetWindowsHookExA called from 0x00401234
  [HIGH] GetAsyncKeyState called from 0x00401567
  [MEDIUM] ToUnicode called from 0x00401890
  [LOW] WriteFile called from 0x00402100

[2] Searching for constants and patterns...
  [MEDIUM] Suspicious constant 0xD at 0x00403000
  [MEDIUM] Suspicious constant 0x100 at 0x00403010

[3] Analyzing suspicious strings...
  [LOW] Suspicious string 'keyboard' at 0x00404100
  [LOW] Suspicious string '.log' at 0x00404120

=== FINAL REPORT ===

Patterns detected: 8
  HIGH severity:   2
  MEDIUM severity: 3
  LOW severity:    3

⚠️  WARNING: Strong suspicion of keylogger behavior!

=== END OF ANALYSIS ===
```

**Interpretation**: Multiple high-severity indicators suggest keylogger functionality.

**For more examples**, see [EXAMPLES.md](EXAMPLES.md)

---

##  Detection Patterns

### High-Risk Indicators (HIGH Severity)

These APIs are **direct indicators** of keyboard monitoring:

| API | Purpose | Risk Level |
|-----|---------|-----------|
| `SetWindowsHookExA/W` | Install keyboard hooks | 🔴 Critical |
| `GetAsyncKeyState` | Poll key states | 🔴 Critical |
| `RegisterRawInputDevices` | Low-level input capture | 🔴 Critical |

**When detected**: Investigate immediately. These are primary keylogger mechanisms.

### Medium-Risk Indicators (MEDIUM Severity)

Supporting functions for processing keyboard input:

| API | Purpose | Risk Level |
|-----|---------|-----------|
| `GetKeyState` | Query key state | 🟡 Moderate |
| `GetKeyboardState` | Get all key states | 🟡 Moderate |
| `ToAscii` / `ToUnicode` | Convert keys to characters | 🟡 Moderate |
| `MapVirtualKeyA/W` | Key code translation | 🟡 Moderate |

**When detected**: Review context. May be legitimate depending on application type.

### Low-Risk Indicators (LOW Severity)

Generic patterns that provide supporting evidence:

| Pattern | Description | Risk Level |
|---------|-------------|-----------|
| File Operations | `CreateFile`, `WriteFile` | 🟢 Low |
| Network Calls | `send`, `HttpSendRequest` | 🟢 Low |
| Suspicious Strings | "keyboard", "keylog", "hook" | 🟢 Low |

**When detected**: Consider as supporting evidence when combined with higher severity findings.

---

## Output Interpretation

### Understanding the Report

#### Risk Levels

```
✓ No significant keylogger patterns detected.
```
**Action**: Binary appears clean.

---

```
ℹ️ Suspicious patterns detected but might be legitimate.
```
**Action**: Manual review recommended. Could be legitimate software.

---

```
⚠️ Suspicious behavior detected. In-depth analysis recommended.
```
**Action**: Further investigation needed. Some high-risk APIs detected.

---

```
⚠️ WARNING: Strong suspicion of keylogger behavior!
```
**Action**: Treat as potentially malicious. Multiple high-severity indicators present.

### Decision Matrix

| HIGH | MEDIUM | LOW | Assessment |
|------|--------|-----|------------|
| 0 | 0 | 0 | ✅ Clean |
| 0 | 0-2 | 0-3 | ℹ️ Likely legitimate |
| 0 | 3+ | Any | ⚠️ Review recommended |
| 1 | 2+ | Any | ⚠️ Suspicious |
| 2+ | Any | Any | 🚨 Likely keylogger |
| 3+ | Any | Any | 🚨 Strong evidence |

---

## Limitations

### What This Tool Cannot Do

 **Dynamic Behavior Detection**
- Cannot detect runtime behavior
- Packed/encrypted executables may evade detection

 **Obfuscation Bypass**
- May miss dynamically resolved API calls
- Cannot detect custom implementations without standard APIs

 **False Positive Elimination**
- Legitimate applications may trigger alerts
- Examples: Games, accessibility tools, remote desktop software

 **Cross-Platform Coverage**
- Currently focused on Windows executables
- Limited support for Linux/macOS keyloggers

### Best Practices

 **Use as part of comprehensive analysis**
 **Combine with dynamic analysis**
 **Consider application context**
 **Verify findings manually**
 **Keep updated with new patterns**

---

## Roadmap

### Version 1.1 (Planned)
- [ ] JSON/CSV export for reports
- [ ] Ghidra bookmarks integration
- [ ] Enhanced obfuscation detection
- [ ] Performance optimizations

### Version 1.2 (Future)
- [ ] Linux keylogger detection
- [ ] macOS keylogger patterns
- [ ] Machine learning-based detection
- [ ] GUI configuration interface

### Version 2.0 (Long-term)
- [ ] Real-time monitoring integration
- [ ] Threat intelligence integration
- [ ] Automated remediation suggestions
- [ ] Multi-binary analysis

 **See full roadmap in** [CHANGELOG.md](CHANGELOG.md)

---

##  Contributing

We welcome contributions from the community! Whether you're fixing bugs, adding features, or improving documentation, your help is appreciated.

### How to Contribute

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/AmazingFeature`)
3. **Commit** your changes (`git commit -m 'Add some AmazingFeature'`)
4. **Push** to the branch (`git push origin feature/AmazingFeature`)
5. **Open** a Pull Request

### Areas for Contribution

-  **Bug Fixes**: Help us squash bugs
-  **New Features**: Add detection patterns or capabilities
-  **Documentation**: Improve guides and examples
-  **Testing**: Create test cases and validate functionality
-  **UI/UX**: Enhance user experience

 **Read our** [Contributing Guide](CONTRIBUTING.md) **for detailed guidelines**

---

## Documentation

| Document | Description |
|----------|-------------|
| [README.md](README.md) | This file - project overview |
| [INSTALLATION.md](INSTALLATION.md) | Detailed installation guide |
| [EXAMPLES.md](EXAMPLES.md) | Usage examples and scenarios |
| [CONTRIBUTING.md](CONTRIBUTING.md) | Contribution guidelines |
| [CHANGELOG.md](CHANGELOG.md) | Version history and changes |
| [SECURITY.md](SECURITY.md) | Security policy and reporting |

---

## License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

### What This Means

 Commercial use  
 Modification  
 Distribution  
 Private use  

 Condition: Include license and copyright notice

---

## Disclaimer

**IMPORTANT**: This tool is intended for **legitimate security research** and **reverse engineering purposes only**.

### Legal Notice

-  Use only on software you own or have authorization to analyze
-  Do not use for malicious purposes
-  Users are responsible for compliance with local laws
-  Authors assume no liability for misuse

### Ethical Use

This tool should be used to:
-  Analyze malware samples for research
-  Audit software for security issues
-  Learn about reverse engineering techniques
-  Perform authorized security assessments

**Always obtain proper authorization before analyzing software.**

---

## Acknowledgments

### Built With

- [Ghidra](https://ghidra-sre.org/) - Reverse engineering framework by NSA
- [Java](https://www.java.com/) - Programming language

### Inspired By

- The reverse engineering and malware analysis community
- MITRE ATT&CK Framework
- Open-source security tools

### Special Thanks

-  **NSA** for creating and open-sourcing Ghidra
-  **Contributors** who help improve this project
-  **Security researchers** who share knowledge and techniques
-  **Open source community** for continuous inspiration

---

## Contact & Support

### Get Help

-  **Documentation**: Check our [docs](INSTALLATION.md)
-  **Bug Reports**: [Open an issue](https://github.com/paolomascia/ghidra-keylogger-detector/issues/new?template=bug_report.md)
-  **Feature Requests**: [Submit an idea](https://github.com/paolomascia/ghidra-keylogger-detector/issues/new?template=feature_request.md)
-  **Discussions**: [GitHub Discussions](https://github.com/paolomascia/ghidra-keylogger-detector/discussions)

### Stay Updated

-  **Star** this repository to show support
-  **Watch** for updates and releases
-  **Subscribe** to release notifications

---

<div align="center">

### If you find this tool useful, please consider giving it a ⭐

[Report Bug](https://github.com/paolomascia/ghidra-keylogger-detector/issues) • [Request Feature](https://github.com/paolomascia/ghidra-keylogger-detector/issues) • [Documentation](INSTALLATION.md)

</div>