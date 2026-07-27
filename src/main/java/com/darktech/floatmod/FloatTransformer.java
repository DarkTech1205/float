package com.darktech.floatmod;

import java.util.HashMap;
import java.util.Map;

/**
 * FloatTransformer - Core transformer that converts double and long operations to float
 * This class handles the bytecode transformation logic
 */
public class FloatTransformer {
    private static final Map<String, String> TYPE_MAPPINGS = new HashMap<>();
    
    static {
        // Map double/long bytecode instructions to float equivalents
        TYPE_MAPPINGS.put("D", "F");  // Double to Float descriptor
        TYPE_MAPPINGS.put("J", "F");  // Long to Float descriptor
        TYPE_MAPPINGS.put("DSTORE", "FSTORE");
        TYPE_MAPPINGS.put("DLOAD", "FLOAD");
        TYPE_MAPPINGS.put("LSTORE", "FSTORE");
        TYPE_MAPPINGS.put("LLOAD", "FLOAD");
        TYPE_MAPPINGS.put("DADD", "FADD");
        TYPE_MAPPINGS.put("DREM", "FREM");
        TYPE_MAPPINGS.put("DMUL", "FMUL");
        TYPE_MAPPINGS.put("DDIV", "FDIV");
        TYPE_MAPPINGS.put("DRETURN", "FRETURN");
        TYPE_MAPPINGS.put("LREM", "FREM");
        TYPE_MAPPINGS.put("LMUL", "FMUL");
        TYPE_MAPPINGS.put("LDIV", "FDIV");
        TYPE_MAPPINGS.put("LRETURN", "FRETURN");
    }
    
    /**
     * Transforms a bytecode instruction from double/long to float
     * @param instruction the original bytecode instruction
     * @return the float-equivalent instruction, or original if no mapping exists
     */
    public static String transformInstruction(String instruction) {
        return TYPE_MAPPINGS.getOrDefault(instruction, instruction);
    }
    
    /**
     * Converts a double value to float (with precision loss)
     */
    public static float doubleToFloat(double value) {
        return (float) value;
    }
    
    /**
     * Converts a long value to float (with precision loss)
     */
    public static float longToFloat(long value) {
        return (float) value;
    }
}
