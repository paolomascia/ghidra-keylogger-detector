# Usage Examples

This document provides practical examples of using the Ghidra Keylogger Detector plugin.

## Table of Contents
- [Basic Usage](#basic-usage)
- [Interpreting Results](#interpreting-results)
- [Common Scenarios](#common-scenarios)
- [False Positives](#false-positives)

## Basic Usage

### Example 1: Simple Keylogger Detection

Running the plugin on a simple keylogger that uses `SetWindowsHookEx`:

```
=== Ghidra Keylogger Detector ===

Analyzing program for keylogger patterns...

[1] Searching for suspicious APIs...
  [HIGH] SetWindowsHookExA called from 0x00401234
  [HIGH] GetAsyncKeyState called from 0x00401567
  [MEDIUM] WriteFile called from 0x00401890

[2] Searching for constants and patterns...
  [MEDIUM] Suspicious constant 0xD at 0x00402000
  [MEDIUM] Suspicious constant 0x100 at 0x00402010

[3] Analyzing suspicious strings...
  [LOW] Suspicious string 'keyboard' at 0x00403100
  [LOW] Suspicious string '.log' at 0x00403120

=== FINAL REPORT ===

Patterns detected: 7
  HIGH severity:   2
  MEDIUM severity: 3
  LOW severity:    2

⚠️  WARNING: Strong suspicion of keylogger behavior!

=== END OF ANALYSIS ===
```

**Analysis**: This is a classic keylogger pattern with hook installation and file logging.

---

### Example 2: Legitimate Application with Keyboard Input

Running the plugin on a text editor or game that legitimately uses keyboard APIs:

```
=== Ghidra Keylogger Detector ===

Analyzing program for keylogger patterns...

[1] Searching for suspicious APIs...
  [MEDIUM] GetKeyState called from 0x00405120
  [MEDIUM] ToUnicode called from 0x00405234

[2] Searching for constants and patterns...
  [MEDIUM] Suspicious constant 0x100 at 0x00406000

[3] Analyzing suspicious strings...
  [LOW] Suspicious string 'input' at 0x00408000

=== FINAL REPORT ===

Patterns detected: 4
  HIGH severity:   0
  MEDIUM severity: 3
  LOW severity:    1

ℹ️  Suspicious patterns detected but might be legitimate.

=== END OF ANALYSIS ===
```

**Analysis**: No high-severity patterns detected. The application likely uses keyboard input legitimately for its functionality.

---

### Example 3: Advanced Keylogger with Network Exfiltration

Running the plugin on a sophisticated keylogger that sends data over the network:

```
=== Ghidra Keylogger Detector ===

Analyzing program for keylogger patterns...

[1] Searching for suspicious APIs...
  [HIGH] SetWindowsHookExW called from 0x00401100
  [HIGH] GetAsyncKeyState called from 0x00401450
  [HIGH] RegisterRawInputDevices called from 0x00401678
  [MEDIUM] ToUnicode called from 0x00401789
  [MEDIUM] MapVirtualKeyW called from 0x00401823
  [LOW] InternetOpenW called from 0x00402100
  [LOW] HttpSendRequestW called from 0x00402345
  [LOW] RegSetValueExW called from 0x00403000

[2] Searching for constants and patterns...
  [MEDIUM] Suspicious constant 0xD at 0x00404000
  [MEDIUM] Suspicious constant 0x2 at 0x00404010
  [MEDIUM] Suspicious constant 0x100 at 0x00404020
  [MEDIUM] Suspicious constant 0x101 at 0x00404030

[3] Analyzing suspicious strings...
  [LOW] Suspicious string 'keylog' at 0x00405100
  [LOW] Suspicious string 'capture' at 0x00405150
  [LOW] Suspicious string 'hook' at 0x00405200

=== FINAL REPORT ===

Patterns detected: 15
  HIGH severity:   3
  MEDIUM severity: 7
  LOW severity:    5

⚠️  WARNING: Strong suspicion of keylogger behavior!

=== END OF ANALYSIS ===
```

**Analysis**: Multiple high-severity indicators combined with network operations suggest a keylogger with remote data exfiltration capabilities.

---

## Interpreting Results

### Severity Levels

#### HIGH Severity
Indicates direct keyboard monitoring capabilities:
- `SetWindowsHookExA/W` - Installing keyboard hooks
- `GetAsyncKeyState` - Polling key states
- `RegisterRawInputDevices` - Low-level input capture

**Action**: Investigate immediately. These APIs are strong indicators of keylogging behavior.

#### MEDIUM Severity
Supporting functions that process keyboard input:
- `GetKeyState`, `GetKeyboardState` - Query keyboard state
- `ToAscii`, `ToUnicode` - Convert virtual keys to characters
- `MapVirtualKeyA/W` - Key code translation

**Action**: Review in context. May be legitimate depending on application type.

#### LOW Severity
Generic indicators:
- File operations, network calls, registry modifications
- Suspicious strings like "keyboard", "keylog", "hook"

**Action**: Consider as supporting evidence when combined with higher severity findings.

---

## Common Scenarios

### Scenario 1: Clean Application

```
Patterns detected: 0
  HIGH severity:   0
  MEDIUM severity: 0
  LOW severity:    0

✓ No significant keylogger patterns detected.
```

**Interpretation**: The application shows no signs of keyboard monitoring behavior.

---

### Scenario 2: Text Input Application

```
Patterns detected: 3
  HIGH severity:   0
  MEDIUM severity: 2
  LOW severity:    1

ℹ️  Suspicious patterns detected but might be legitimate.
```

**Interpretation**: Likely a legitimate application that processes keyboard input (text editor, IDE, game). Manual review recommended.

---

### Scenario 3: Suspicious Application

```
Patterns detected: 8
  HIGH severity:   1
  MEDIUM severity: 4
  LOW severity:    3

⚠️  Suspicious behavior detected. In-depth analysis recommended.
```

**Interpretation**: The application uses some high-risk APIs. Further analysis needed to determine intent.

---

### Scenario 4: Confirmed Keylogger

```
Patterns detected: 12
  HIGH severity:   3
  MEDIUM severity: 6
  LOW severity:    3

⚠️  WARNING: Strong suspicion of keylogger behavior!
```

**Interpretation**: Multiple high-severity indicators suggest keylogger functionality. Treat as malicious until proven otherwise.

---

## False Positives

### Common Legitimate Uses

#### 1. Gaming Applications
Games often use `GetAsyncKeyState` for responsive controls:

```
[HIGH] GetAsyncKeyState called from 0x00401234
[MEDIUM] GetKeyState called from 0x00401456
```

**How to verify**: Check for game-related strings, graphics APIs, and absence of logging/network operations.

---

#### 2. Accessibility Software
Screen readers and input assistants may use hooks:

```
[HIGH] SetWindowsHookExW called from 0x00402000
[MEDIUM] ToUnicode called from 0x00402100
```

**How to verify**: Look for accessibility-related strings, UI automation APIs, and legitimate vendor signatures.

---

#### 3. Macro/Automation Tools
Legitimate automation software may monitor keyboard:

```
[HIGH] RegisterRawInputDevices called from 0x00403000
[MEDIUM] MapVirtualKeyW called from 0x00403200
```

**How to verify**: Check for automation-related functionality, user configuration interfaces, and proper software attribution.

---

#### 4. Remote Desktop Software
Remote control applications need keyboard capture:

```
[HIGH] GetAsyncKeyState called from 0x00404000
[LOW] send called from 0x00404500
```

**How to verify**: Look for networking code, screen capture APIs, and established vendor attribution.

---

## Advanced Analysis Tips

### 1. Cross-Reference Findings
When you find suspicious APIs, navigate to their call sites in Ghidra:
- Select the address in the console output
- Use "Go To" (G key) to jump to that location
- Analyze the surrounding code for context

### 2. Check Function Flow
Examine the call graph:
- Does the keyboard capture function connect to file writing?
- Is there a path from keyboard capture to network transmission?
- Are there obfuscation techniques in use?

### 3. Look for Persistence Mechanisms
Check registry operations:
- `HKEY_CURRENT_USER\Software\Microsoft\Windows\CurrentVersion\Run`
- Startup folder modifications
- Service installation

### 4. Analyze Strings in Context
Navigate to suspicious string addresses:
- Check what functions reference them
- Look for encryption/obfuscation nearby
- Identify configuration or logging formats

---

## Example Workflow

### Step-by-Step Analysis of Suspicious Binary

1. **Run the plugin** to get initial findings
2. **Review high-severity findings first**
   - Navigate to `SetWindowsHookEx` call site at 0x00401234
   - Analyze the hook procedure function
3. **Check for data flow**
   - Trace from keyboard capture to data storage/transmission
   - Look for encryption or encoding
4. **Examine strings**
   - Navigate to suspicious string locations
   - Identify file paths, URLs, or configuration
5. **Document findings**
   - Note all suspicious behaviors
   - Take screenshots of key code sections
   - Export function graphs if needed

---

## Troubleshooting

### Plugin Returns No Results on Known Keylogger

**Possible causes**:
- Binary is packed/obfuscated
- API calls are dynamically resolved
- Custom implementation without standard Windows APIs

**Solutions**:
- Unpack the binary first
- Analyze import table reconstruction
- Look for manual syscall implementations

### Too Many False Positives

**Possible causes**:
- Analyzing legitimate system utilities
- Developer tools or debugging software

**Solutions**:
- Consider the application's purpose
- Check for digital signatures from known vendors
- Review the entire context, not just individual findings

### Plugin Crashes or Errors

**Possible causes**:
- Corrupted binary
- Unsupported architecture
- Ghidra version incompatibility

**Solutions**:
- Verify binary integrity
- Check Ghidra version (10.0+)
- Review console for specific error messages

---

## Additional Resources

- [MITRE ATT&CK: Input Capture](https://attack.mitre.org/techniques/T1056/)
- [Windows Hook API Documentation](https://docs.microsoft.com/en-us/windows/win32/winmsg/hooks)
- [Ghidra Documentation](https://ghidra-sre.org/)