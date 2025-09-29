// Ghidra Keylogger Detection Plugin
// @author 
// @category Analysis
// @keybinding 
// @menupath Analysis.Detect Keylogger Patterns
// @toolbar 

import ghidra.app.script.GhidraScript;
import ghidra.program.model.address.Address;
import ghidra.program.model.listing.*;
import ghidra.program.model.symbol.*;
import ghidra.program.model.scalar.Scalar;
import java.util.*;

/**
 * Ghidra plugin to identify common keylogger patterns
 * Searches for suspicious Windows APIs, keyboard hooks, and logging patterns
 */
public class KeyloggerDetectorPlugin extends GhidraScript {
    
    // Windows APIs commonly used by keyloggers
    private static final String[] SUSPICIOUS_APIS = {
        // Hook Functions
        "SetWindowsHookExA", "SetWindowsHookExW",
        "GetAsyncKeyState", "GetKeyState", "GetKeyboardState",
        "RegisterRawInputDevices",
        
        // Keyboard Input Functions
        "GetKeyNameTextA", "GetKeyNameTextW",
        "MapVirtualKeyA", "MapVirtualKeyW",
        "ToAscii", "ToUnicode",
        
        // File Operations (to save logs)
        "CreateFileA", "CreateFileW",
        "WriteFile", "WriteFileEx",
        "fopen", "fwrite", "fprintf",
        
        // Network Operations (to exfiltrate data)
        "send", "sendto", "WSASend",
        "InternetOpenA", "InternetOpenW",
        "HttpSendRequestA", "HttpSendRequestW",
        
        // Registry Operations (for persistence)
        "RegSetValueExA", "RegSetValueExW",
        "RegCreateKeyExA", "RegCreateKeyExW"
    };
    
    // Suspicious code patterns
    private static final String[] HOOK_PATTERNS = {
        "WH_KEYBOARD_LL",
        "WH_KEYBOARD",
        "VK_",
        "RIDEV_INPUTSINK"
    };
    
    private List<SuspiciousPattern> detectedPatterns = new ArrayList<>();
    
    @Override
    public void run() throws Exception {
        println("=== Ghidra Keylogger Detector ===\n");
        println("Analyzing program for keylogger patterns...\n");
        
        // Phase 1: Search for suspicious APIs
        println("[1] Searching for suspicious APIs...");
        searchSuspiciousAPIs();
        
        // Phase 2: Analyze suspicious constants
        println("\n[2] Searching for constants and patterns...");
        searchSuspiciousConstants();
        
        // Phase 3: Analyze suspicious strings
        println("\n[3] Analyzing suspicious strings...");
        searchSuspiciousStrings();
        
        // Phase 4: Final report
        println("\n=== FINAL REPORT ===");
        generateReport();
    }
    
    private void searchSuspiciousAPIs() throws Exception {
        SymbolTable symTable = currentProgram.getSymbolTable();
        
        for (String api : SUSPICIOUS_APIS) {
            SymbolIterator symbols = symTable.getSymbols(api);
            
            while (symbols.hasNext()) {
                Symbol symbol = symbols.next();
                Address addr = symbol.getAddress();
                
                // Find references to this API
                Reference[] refs = getReferencesTo(addr);
                
                if (refs.length > 0) {
                    SuspiciousPattern pattern = new SuspiciousPattern();
                    pattern.type = "API Call";
                    pattern.name = api;
                    pattern.severity = calculateAPISeverity(api);
                    
                    for (Reference ref : refs) {
                        Address callSite = ref.getFromAddress();
                        pattern.addresses.add(callSite);
                        
                        println(String.format("  [%s] %s called from %s", 
                            pattern.severity, api, callSite));
                    }
                    
                    detectedPatterns.add(pattern);
                }
            }
        }
    }
    
    private void searchSuspiciousConstants() throws Exception {
        Listing listing = currentProgram.getListing();
        
        // Search for typical keylogger constants
        int[] suspiciousConstants = {
            0x0D,    // WH_KEYBOARD_LL
            0x02,    // WH_KEYBOARD
            0x100,   // WM_KEYDOWN
            0x101,   // WM_KEYUP
            0x104,   // WM_SYSKEYDOWN
            0x105    // WM_SYSKEYUP
        };
        
        InstructionIterator instructions = listing.getInstructions(true);
        
        while (instructions.hasNext() && !monitor.isCancelled()) {
            Instruction instr = instructions.next();
            
            // Analyze instruction operands
            for (int i = 0; i < instr.getNumOperands(); i++) {
                Object[] objs = instr.getOpObjects(i);
                
                for (Object obj : objs) {
                    if (obj instanceof Scalar) {
                        Scalar scalar = (Scalar) obj;
                        long value = scalar.getValue();
                        
                        for (int constant : suspiciousConstants) {
                            if (value == constant) {
                                SuspiciousPattern pattern = new SuspiciousPattern();
                                pattern.type = "Constant";
                                pattern.name = String.format("0x%X", constant);
                                pattern.severity = "MEDIUM";
                                pattern.addresses.add(instr.getAddress());
                                
                                println(String.format("  [MEDIUM] Suspicious constant %s at %s", 
                                    pattern.name, instr.getAddress()));
                                
                                detectedPatterns.add(pattern);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void searchSuspiciousStrings() throws Exception {
        Listing listing = currentProgram.getListing();
        DataIterator data = listing.getDefinedData(true);
        
        String[] suspiciousKeywords = {
            "keyboard", "keylog", "hook", "capture",
            ".log", "keystrokes", "pressed", "input"
        };
        
        while (data.hasNext() && !monitor.isCancelled()) {
            Data d = data.next();
            
            if (d.hasStringValue()) {
                String str = d.getDefaultValueRepresentation();
                str = str.toLowerCase();
                
                for (String keyword : suspiciousKeywords) {
                    if (str.contains(keyword)) {
                        SuspiciousPattern pattern = new SuspiciousPattern();
                        pattern.type = "String";
                        pattern.name = keyword;
                        pattern.severity = "LOW";
                        pattern.addresses.add(d.getAddress());
                        
                        println(String.format("  [LOW] Suspicious string '%s' at %s", 
                            keyword, d.getAddress()));
                        
                        detectedPatterns.add(pattern);
                        break;
                    }
                }
            }
        }
    }
    
    private String calculateAPISeverity(String api) {
        // High-risk APIs
        if (api.contains("SetWindowsHookEx") || 
            api.equals("GetAsyncKeyState") ||
            api.equals("RegisterRawInputDevices")) {
            return "HIGH";
        }
        
        // Medium-risk APIs
        if (api.contains("GetKey") || 
            api.contains("MapVirtual") ||
            api.contains("ToAscii") ||
            api.contains("ToUnicode")) {
            return "MEDIUM";
        }
        
        return "LOW";
    }
    
    private void generateReport() {
        int high = 0, medium = 0, low = 0;
        
        for (SuspiciousPattern pattern : detectedPatterns) {
            switch (pattern.severity) {
                case "HIGH": high++; break;
                case "MEDIUM": medium++; break;
                case "LOW": low++; break;
            }
        }
        
        println(String.format("\nPatterns detected: %d", detectedPatterns.size()));
        println(String.format("  HIGH severity:   %d", high));
        println(String.format("  MEDIUM severity: %d", medium));
        println(String.format("  LOW severity:    %d", low));
        
        if (high >= 3) {
            println("\n⚠️  WARNING: Strong suspicion of keylogger behavior!");
        } else if (high >= 1 && medium >= 2) {
            println("\n⚠️  Suspicious behavior detected. In-depth analysis recommended.");
        } else if (detectedPatterns.size() > 0) {
            println("\nℹ️  Suspicious patterns detected but might be legitimate.");
        } else {
            println("\n✓ No significant keylogger patterns detected.");
        }
        
        println("\n=== END OF ANALYSIS ===");
    }
    
    // Helper class to store detected patterns
    private class SuspiciousPattern {
        String type;
        String name;
        String severity;
        List<Address> addresses = new ArrayList<>();
    }
}