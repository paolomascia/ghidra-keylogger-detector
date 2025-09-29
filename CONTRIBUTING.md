# Contributing to Ghidra Keylogger Detector

First off, thank you for considering contributing to Ghidra Keylogger Detector! It's people like you that make this tool better for everyone in the security research community.

## Table of Contents

- [Code of Conduct](#code-of-conduct)
- [How Can I Contribute?](#how-can-i-contribute)
- [Getting Started](#getting-started)
- [Development Workflow](#development-workflow)
- [Coding Standards](#coding-standards)
- [Testing Guidelines](#testing-guidelines)
- [Documentation](#documentation)
- [Commit Messages](#commit-messages)
- [Pull Request Process](#pull-request-process)

## Code of Conduct

### Our Pledge

We are committed to providing a welcoming and inspiring community for all. Please be respectful and constructive in all interactions.

### Our Standards

**Positive behaviors include:**
- Using welcoming and inclusive language
- Being respectful of differing viewpoints
- Gracefully accepting constructive criticism
- Focusing on what is best for the community
- Showing empathy towards others

**Unacceptable behaviors include:**
- Trolling, insulting/derogatory comments, and personal attacks
- Public or private harassment
- Publishing others' private information without permission
- Other conduct which could reasonably be considered inappropriate

## How Can I Contribute?

### Reporting Bugs

Before creating bug reports, please check the [existing issues](https://github.com/paolomascia/ghidra-keylogger-detector/issues) to avoid duplicates.

**When creating a bug report, include:**

- **Clear and descriptive title**
- **Detailed description** of the issue
- **Steps to reproduce** the behavior
  1. Load binary '...'
  2. Run plugin '...'
  3. Observe error '...'
- **Expected behavior** - what you expected to happen
- **Actual behavior** - what actually happened
- **Environment details:**
  - Ghidra version (e.g., 10.3)
  - Java version (e.g., JDK 17)
  - Operating system (e.g., Windows 11, Ubuntu 22.04)
  - Plugin version (e.g., 1.0.0)
- **Console output** or error messages (use code blocks)
- **Binary information** (if applicable and safe to share)
- **Screenshots** if relevant

### Suggesting Enhancements

Enhancement suggestions are tracked as GitHub issues. 

**When creating an enhancement suggestion, include:**

- **Clear and descriptive title**
- **Detailed description** of the proposed feature
- **Use case** - explain why this would be useful
- **Examples** of how it would work
- **Mockups or diagrams** (if applicable)
- **Implementation ideas** (if you have them)
- **Alternatives considered**
- **Priority level** (Critical/High/Medium/Low)

### Your First Code Contribution

Unsure where to begin? Look for issues labeled:
- `good first issue` - Simple issues perfect for newcomers
- `help wanted` - Issues where we need community help
- `documentation` - Documentation improvements

## Getting Started

### Development Setup

1. **Fork the repository**
   ```bash
   # Click "Fork" button on GitHub
   ```

2. **Clone your fork**
   ```bash
   git clone https://github.com/YOUR-USERNAME/ghidra-keylogger-detector.git
   cd ghidra-keylogger-detector
   ```

3. **Add upstream remote**
   ```bash
   git remote add upstream https://github.com/paolomascia/ghidra-keylogger-detector.git
   ```

4. **Set up development environment**
   - Install Ghidra 10.0+
   - Install JDK 17+
   - Install your preferred IDE (IntelliJ IDEA, Eclipse, VS Code)

5. **Create a branch**
   ```bash
   git checkout -b feature/your-feature-name
   # or
   git checkout -b fix/bug-description
   ```

### Testing Your Changes

1. **Copy the plugin to Ghidra**
   ```bash
   cp KeyloggerDetectorPlugin.java ~/ghidra_scripts/
   ```

2. **Test in Ghidra**
   - Load various binaries (clean and suspicious)
   - Verify the plugin runs without errors
   - Check output format and accuracy
   - Test edge cases

3. **Verify documentation**
   - Update relevant documentation
   - Check for typos and clarity
   - Ensure examples still work

## Development Workflow

### Branch Naming Convention

- `feature/description` - New features
- `fix/description` - Bug fixes
- `docs/description` - Documentation updates
- `refactor/description` - Code refactoring
- `test/description` - Test additions/modifications

**Examples:**
```bash
feature/linux-keylogger-detection
fix/null-pointer-exception
docs/update-installation-guide
refactor/optimize-api-search
test/add-unit-tests
```

### Keeping Your Fork Updated

```bash
# Fetch upstream changes
git fetch upstream

# Merge upstream changes into your branch
git checkout main
git merge upstream/main

# Update your feature branch
git checkout feature/your-feature
git rebase main
```

## Coding Standards

### Java Style Guide

Follow these conventions for consistency:

#### Indentation and Formatting
```java
// Use 4 spaces for indentation (no tabs)
public class Example {
    private String name;
    
    public void method() {
        if (condition) {
            doSomething();
        }
    }
}
```

#### Naming Conventions
```java
// Classes: PascalCase
public class KeyloggerDetector { }

// Methods: camelCase
public void searchSuspiciousAPIs() { }

// Constants: UPPER_SNAKE_CASE
private static final String[] SUSPICIOUS_APIS = { };

// Variables: camelCase
private List<SuspiciousPattern> detectedPatterns;

// Private members: camelCase with descriptive names
private int highSeverityCount;
```

#### Line Length
- Keep lines under **100 characters** when possible
- Break long lines logically:
```java
// Good
String message = String.format(
    "Detected %s at address %s with severity %s",
    apiName, address, severity
);

// Avoid
String message = String.format("Detected %s at address %s with severity %s", apiName, address, severity);
```

#### Comments and Documentation
```java
/**
 * Searches for suspicious API calls in the binary.
 * 
 * This method iterates through the symbol table looking for
 * Windows APIs commonly used by keyloggers.
 * 
 * @throws Exception if symbol table cannot be accessed
 */
private void searchSuspiciousAPIs() throws Exception {
    // Implementation
}

// Use inline comments for complex logic
// Check if this is a keyboard hook constant
if (value == 0x0D || value == 0x02) {
    // WH_KEYBOARD_LL or WH_KEYBOARD
}
```

#### Code Organization
```java
// Order: constants, fields, constructor, public methods, private methods
public class KeyloggerDetectorPlugin extends GhidraScript {
    // 1. Constants
    private static final String[] SUSPICIOUS_APIS = { };
    
    // 2. Instance fields
    private List<SuspiciousPattern> detectedPatterns;
    
    // 3. Public methods
    @Override
    public void run() throws Exception { }
    
    // 4. Private helper methods
    private void searchSuspiciousAPIs() { }
    
    // 5. Inner classes
    private class SuspiciousPattern { }
}
```

### Code Quality Principles

1. **DRY (Don't Repeat Yourself)**
   - Extract common logic into methods
   - Use loops instead of duplicating code

2. **KISS (Keep It Simple, Stupid)**
   - Write clear, straightforward code
   - Avoid unnecessary complexity

3. **Single Responsibility**
   - Each method should do one thing well
   - Keep methods focused and concise

4. **Error Handling**
   ```java
   try {
       // Risky operation
   } catch (SpecificException e) {
       println("Error: " + e.getMessage());
       // Handle gracefully
   }
   ```

## Testing Guidelines

### Manual Testing Checklist

Before submitting a PR, test with:

- [ ] **Clean binary** (e.g., notepad.exe)
  - Should report few or no findings
  
- [ ] **Legitimate app with keyboard input** (e.g., text editor)
  - Should report medium/low severity only
  
- [ ] **Known keylogger sample** (if available)
  - Should report multiple high-severity findings
  
- [ ] **Large binary** (>10MB)
  - Should complete without crashing
  
- [ ] **Corrupted binary**
  - Should handle errors gracefully

### Test Cases for New Features

When adding new detection patterns:

```java
// Document the test case
// Test: Detecting SetWindowsHookExA
// Expected: HIGH severity at call site
// Binary: sample_keylogger.exe
```

## Documentation

### When to Update Documentation

Update documentation when you:
- Add new features
- Change existing behavior
- Fix bugs that affect usage
- Add new detection patterns

### Documentation Files to Update

| Change Type | Files to Update |
|------------|----------------|
| New feature | README.md, EXAMPLES.md, CHANGELOG.md |
| Bug fix | CHANGELOG.md |
| New API detection | README.md (Features section) |
| Installation changes | INSTALLATION.md |
| Usage changes | EXAMPLES.md |

### Documentation Style

- Use clear, concise language
- Include code examples where helpful
- Add screenshots for visual features
- Keep formatting consistent
- Check spelling and grammar

## Commit Messages

### Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Types

- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation changes
- `style`: Code formatting (no logic change)
- `refactor`: Code restructuring
- `test`: Adding tests
- `chore`: Maintenance tasks

### Examples

```bash
# Good commit messages
feat(detection): add support for Linux keylogger APIs
fix(search): handle null pointer in constant analysis
docs(readme): update installation instructions
refactor(api-search): optimize symbol table iteration

# Bad commit messages
fixed bug
update
changes
asdf
```

### Best Practices

- Use present tense ("add feature" not "added feature")
- Keep subject line under 50 characters
- Capitalize subject line
- No period at the end of subject
- Use body to explain "what" and "why" vs "how"

## Pull Request Process

### Before Submitting

1. **Update your branch**
   ```bash
   git fetch upstream
   git rebase upstream/main
   ```

2. **Test thoroughly**
   - Run the plugin on multiple binaries
   - Verify no regressions
   - Check console output

3. **Update documentation**
   - Update README if needed
   - Add to CHANGELOG under [Unreleased]
   - Update EXAMPLES if behavior changed

4. **Review your changes**
   ```bash
   git diff upstream/main
   ```

5. **Clean commit history**
   ```bash
   # Squash multiple commits if needed
   git rebase -i upstream/main
   ```

### Creating the Pull Request

1. **Push to your fork**
   ```bash
   git push origin feature/your-feature
   ```

2. **Create PR on GitHub**
   - Go to the original repository
   - Click "New Pull Request"
   - Select your fork and branch

3. **Fill out PR template**
   ```markdown
   ## Description
   Brief description of changes
   
   ## Motivation
   Why is this change needed?
   
   ## Changes Made
   - Added X
   - Fixed Y
   - Updated Z
   
   ## Testing
   - Tested with binary A
   - Verified behavior B
   
   ## Checklist
   - [ ] Code follows style guidelines
   - [ ] Documentation updated
   - [ ] Tests pass
   - [ ] CHANGELOG updated
   ```

### PR Review Process

1. **Automated checks** must pass
   - CI/CD pipeline
   - Code validation

2. **Code review** by maintainers
   - May request changes
   - Address feedback promptly

3. **Approval and merge**
   - Once approved, maintainers will merge
   - Your contribution will be credited

### After Your PR is Merged

1. **Delete your branch**
   ```bash
   git branch -d feature/your-feature
   git push origin --delete feature/your-feature
   ```

2. **Update your fork**
   ```bash
   git checkout main
   git pull upstream main
   git push origin main
   ```

3. **Celebrate!** 🎉 You've contributed to open source!

## Adding New Detection Patterns

### Step-by-Step Guide

1. **Research the pattern**
   - Document why it's suspicious
   - Find real-world examples
   - Determine appropriate severity

2. **Add to detection arrays**
   ```java
   private static final String[] SUSPICIOUS_APIS = {
       // Existing APIs...
       "NewSuspiciousAPI",  // Brief explanation
   };
   ```

3. **Implement detection logic**
   - Follow existing patterns
   - Handle edge cases
   - Add error handling

4. **Update severity calculation**
   ```java
   private String calculateAPISeverity(String api) {
       if (api.equals("NewSuspiciousAPI")) {
           return "HIGH";
       }
       // Existing logic...
   }
   ```

5. **Document in README**
   - Add to Features section
   - Explain what it detects

6. **Add examples**
   - Update EXAMPLES.md
   - Show sample output

7. **Update CHANGELOG**
   - Add under [Unreleased]
   - Describe the new pattern

## Questions or Need Help?

- **Check existing issues**: [GitHub Issues](https://github.com/paolomascia/ghidra-keylogger-detector/issues)
- **Ask questions**: Open a new issue with the `question` label
- **Join discussions**: Participate in GitHub Discussions (if enabled)
- **Be patient**: Maintainers are volunteers and may take time to respond

## Recognition

Contributors will be recognized in:
- GitHub contributors list
- Release notes
- README acknowledgments section (for significant contributions)

## License

By contributing, you agree that your contributions will be licensed under the MIT License.

---

Thank you for reading this guide! We look forward to your contributions! 🚀