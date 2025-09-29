# Installation Guide

This guide provides detailed instructions for installing the Ghidra Keylogger Detector plugin.

## Table of Contents
- [Prerequisites](#prerequisites)
- [Installation Methods](#installation-methods)
- [Verification](#verification)
- [Troubleshooting](#troubleshooting)
- [Updating](#updating)
- [Uninstallation](#uninstallation)

## Prerequisites

### Required Software

1. **Ghidra** (Version 10.0 or higher)
   - Download from: https://ghidra-sre.org/
   - Verify installation by launching Ghidra successfully

2. **Java Development Kit (JDK)** (Version 17 or higher)
   - Download from: https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/
   - Verify installation:
     ```bash
     java -version
     ```
     Should display version 17 or higher

### System Requirements

- **Operating System**: Windows 10+, Linux, or macOS
- **RAM**: 4GB minimum (8GB recommended)
- **Disk Space**: 100MB for Ghidra scripts directory

## Installation Methods

### Method 1: Direct Installation (Recommended)

This is the simplest method for most users.

#### Windows

1. Open Command Prompt or PowerShell
2. Navigate to your downloads:
   ```cmd
   cd %USERPROFILE%\Downloads
   ```
3. Clone the repository:
   ```cmd
   git clone https://github.com/paolomascia/ghidra-keylogger-detector.git
   ```
4. Copy the plugin to Ghidra scripts directory:
   ```cmd
   copy ghidra-keylogger-detector\KeyloggerDetectorPlugin.java %USERPROFILE%\ghidra_scripts\
   ```

#### Linux / macOS

1. Open Terminal
2. Navigate to your downloads:
   ```bash
   cd ~/Downloads
   ```
3. Clone the repository:
   ```bash
   git clone https://github.com/paolomascia/ghidra-keylogger-detector.git
   ```
4. Copy the plugin to Ghidra scripts directory:
   ```bash
   cp ghidra-keylogger-detector/KeyloggerDetectorPlugin.java ~/ghidra_scripts/
   ```

### Method 2: Custom Script Directory

If you prefer to keep the plugin in the repository folder:

1. Clone the repository:
   ```bash
   git clone https://github.com/paolomascia/ghidra-keylogger-detector.git
   cd ghidra-keylogger-detector
   ```

2. Launch Ghidra

3. Open the Script Manager:
   - Menu: **Window → Script Manager**
   - Or press the Script Manager icon in the toolbar

4. Add the repository as a script directory:
   - Click the **"Manage Script Directories"** button (folder icon)
   - Click **"Add"** button (green plus icon)
   - Navigate to the cloned repository folder
   - Select the folder and click **"OK"**
   - The plugin should now appear in the Script Manager

### Method 3: Manual Download

If you don't have git installed:

1. Download the repository:
   - Go to: https://github.com/paolomascia/ghidra-keylogger-detector
   - Click the green **"Code"** button
   - Select **"Download ZIP"**

2. Extract the ZIP file to your desired location

3. Copy `KeyloggerDetectorPlugin.java` to Ghidra's scripts directory:
   - **Windows**: `%USERPROFILE%\ghidra_scripts\`
   - **Linux/macOS**: `~/ghidra_scripts/`

## Verification

### Verify Installation

1. Launch Ghidra

2. Open any project (or create a new one for testing)

3. Open the Script Manager:
   - **Window → Script Manager**

4. In the filter box, type: `keylogger`

5. You should see **KeyloggerDetectorPlugin.java** in the list

6. Check the script details:
   - Category: Analysis
   - Description: Should show the plugin description

### Test Run

To verify the plugin works correctly:

1. Load a test binary in Ghidra (any Windows executable)

2. Wait for auto-analysis to complete

3. In Script Manager, find **KeyloggerDetectorPlugin**

4. Double-click or click **"Run"** button

5. Check the console output:
   - Should display "=== Ghidra Keylogger Detector ==="
   - Should complete without errors

## Configuration

### Ghidra Script Manager Settings

#### Setting Up Keyboard Shortcut (Optional)

1. In Script Manager, right-click on **KeyloggerDetectorPlugin**
2. Select **"Assign Key Binding"**
3. Press your desired key combination (e.g., `Ctrl+Shift+K`)
4. Click **"OK"**

#### Adding to Toolbar (Optional)

1. Right-click on **KeyloggerDetectorPlugin**
2. Select **"Add to Tool"**
3. The plugin icon will appear in your toolbar

#### Adding to Menu (Optional)

The plugin automatically appears in: **Analysis → Detect Keylogger Patterns**

## Troubleshooting

### Plugin Not Appearing in Script Manager

**Possible causes**:
- File not in correct directory
- Script Manager needs refresh

**Solutions**:
1. Verify file location:
   ```bash
   # Linux/macOS
   ls ~/ghidra_scripts/KeyloggerDetectorPlugin.java
   
   # Windows
   dir %USERPROFILE%\ghidra_scripts\KeyloggerDetectorPlugin.java
   ```

2. Refresh Script Manager:
   - Click the **"Refresh"** button (circular arrow icon)
   - Or close and reopen Script Manager

3. Check script directories:
   - Script Manager → **"Manage Script Directories"**
   - Verify your scripts folder is listed

### Plugin Shows Errors When Running

**Error: "Cannot find symbol table"**
- **Cause**: No program loaded or analysis not complete
- **Solution**: Load a binary and wait for auto-analysis to finish

**Error: "Java compilation error"**
- **Cause**: Java syntax error or wrong JDK version
- **Solution**: 
  - Verify JDK 17+ is installed
  - Re-download the plugin file
  - Check for file corruption

**Error: "Permission denied"**
- **Cause**: Insufficient file permissions
- **Solution**: 
  - Run Ghidra with appropriate permissions
  - Check file ownership and permissions

### Plugin Runs But Shows No Output

**Possible causes**:
- Binary has no suspicious patterns
- Console not visible

**Solutions**:
1. Show console window:
   - **Window → Console**
   - Or press console icon in toolbar

2. Test with a known sample:
   - Try analyzing a different binary
   - Look for any Windows executable with keyboard input

## Updating

### Update from Git

If you installed using git:

```bash
cd ~/path/to/ghidra-keylogger-detector
git pull origin main

# Then copy updated file
cp KeyloggerDetectorPlugin.java ~/ghidra_scripts/
```

### Manual Update

1. Download the latest version
2. Replace the old `KeyloggerDetectorPlugin.java` file
3. Refresh Script Manager in Ghidra

### Check Current Version

The version is noted at the top of the plugin file and in CHANGELOG.md.

## Uninstallation

### Remove Plugin

Simply delete the plugin file:

```bash
# Linux/macOS
rm ~/ghidra_scripts/KeyloggerDetectorPlugin.java

# Windows
del %USERPROFILE%\ghidra_scripts\KeyloggerDetectorPlugin.java
```

### Remove from Custom Directory

If you added a custom script directory:

1. Script Manager → **"Manage Script Directories"**
2. Select the directory
3. Click **"Remove"** button (red minus icon)

### Clean Uninstall

To remove all traces:

1. Delete the plugin file (as above)
2. Remove the repository folder
3. Remove custom script directories from Ghidra
4. Remove any keyboard shortcuts assigned to the plugin

## Getting Help

If you encounter issues not covered here:

1. Check the [GitHub Issues](https://github.com/paolomascia/ghidra-keylogger-detector/issues)
2. Review the [EXAMPLES.md](EXAMPLES.md) for usage guidance
3. Create a new issue with:
   - Your Ghidra version
   - Your OS and Java version
   - Complete error messages
   - Steps to reproduce

## Next Steps

After installation:
- Read [EXAMPLES.md](EXAMPLES.md) for usage examples
- Review [CONTRIBUTING.md](CONTRIBUTING.md) if you want to contribute
- Check [SECURITY.md](SECURITY.md) for security considerations

---

**Note**: Always ensure you have proper authorization before analyzing any software.