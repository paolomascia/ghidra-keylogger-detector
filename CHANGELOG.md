# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Planned Features
- Support for Linux/macOS keylogger detection patterns
- JSON and CSV export functionality for reports
- Integration with Ghidra's bookmarks system for flagging suspicious code
- GUI configuration interface for customizing detection rules
- Machine learning-based pattern detection
- Detection of obfuscated API calls (dynamic resolution, custom syscalls)
- Support for analyzing packed/compressed executables
- Cross-reference analysis between multiple binaries
- Timeline visualization of suspicious behaviors
- Integration with VirusTotal API for threat intelligence

### Under Consideration
- Python port for standalone command-line usage
- Browser extension for quick binary analysis
- Database of known keylogger signatures
- Automatic report generation with remediation suggestions
- Support for Android/iOS keylogger detection

## [1.0.0] - 2025-09-29

### Added
- **Initial release** of Ghidra Keylogger Detector plugin
- **Suspicious API Detection** for Windows executables:
  - Keyboard hook functions (`SetWindowsHookExA`, `SetWindowsHookExW`)
  - Key state monitoring (`GetAsyncKeyState`, `GetKeyState`, `GetKeyboardState`)
  - Raw input device registration (`RegisterRawInputDevices`)
  - Keyboard input conversion (`GetKeyNameText`, `MapVirtualKey`, `ToAscii`, `ToUnicode`)
  - File operations for logging (`CreateFile`, `WriteFile`, `fopen`, `fwrite`)
  - Network operations for exfiltration (`send`, `WSASend`, `InternetOpen`, `HttpSendRequest`)
  - Registry operations for persistence (`RegSetValueEx`, `RegCreateKeyEx`)
- **Constant Analysis** for keyboard-related values:
  - Hook types (`WH_KEYBOARD` = 0x02, `WH_KEYBOARD_LL` = 0x0D)
  - Keyboard window messages (`WM_KEYDOWN` = 0x100, `WM_KEYUP` = 0x101)
  - System keyboard messages (`WM_SYSKEYDOWN` = 0x104, `WM_SYSKEYUP` = 0x105)
- **String Analysis** for suspicious keywords:
  - Keywords: "keyboard", "keylog", "hook", "capture", ".log", "keystrokes", "pressed", "input"
- **Three-tier severity classification system**:
  - HIGH: Direct keyboard monitoring APIs
  - MEDIUM: Supporting functions for input processing
  - LOW: Generic indicators and suspicious strings
- **Comprehensive console reporting**:
  - Pattern count by severity level
  - Address tracking for all detected patterns
  - Risk assessment summary
  - Actionable recommendations
- **Address tracking** for all detected patterns to enable manual verification
- **Progress monitoring** with cancellable analysis
- **Pattern categorization** by type (API Call, Constant, String)

### Documentation
- Complete README.md with project overview, features, and usage instructions
- INSTALLATION.md with detailed setup guide for Windows, Linux, and macOS
- EXAMPLES.md with real-world usage scenarios and output interpretation
- CONTRIBUTING.md with guidelines for contributors
- SECURITY.md with vulnerability reporting procedures
- LICENSE file (MIT License)
- Issue templates for bug reports and feature requests
- GitHub Actions workflow for continuous integration

### Infrastructure
- GitHub repository structure with proper organization
- CI/CD pipeline for automated validation
- Markdown linting for documentation quality
- Java syntax validation
- Release readiness checks

### Known Limitations
- Static analysis only (no runtime behavior detection)
- Windows-focused (limited support for other operating systems)
- May produce false positives with legitimate applications (games, accessibility tools)
- Cannot detect heavily obfuscated or packed executables without unpacking
- No support for dynamically resolved API calls

## Version History

### Version Numbering
This project uses [Semantic Versioning](https://semver.org/):
- **MAJOR** version for incompatible API changes
- **MINOR** version for added functionality in a backward compatible manner
- **PATCH** version for backward compatible bug fixes

### Release Schedule
- **Major releases**: As needed for significant features or breaking changes
- **Minor releases**: Quarterly for new features
- **Patch releases**: As needed for bug fixes

## Upgrading

### From Future Versions
Upgrade instructions will be provided here for each version transition.

### Breaking Changes
Any breaking changes will be clearly documented in the version section where they are introduced.

## Support

For questions about changes or upgrade issues:
- Check the [GitHub Issues](https://github.com/paolomascia/ghidra-keylogger-detector/issues)
- Review the [Documentation](README.md)
- Contact the maintainers

---

[Unreleased]: https://github.com/paolomascia/ghidra-keylogger-detector/compare/v1.0.0...HEAD
[1.0.0]: https://github.com/paolomascia/ghidra-keylogger-detector/releases/tag/v1.0.0