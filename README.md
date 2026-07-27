# Float Mod

A Minecraft Fabric mod that transforms all `double` and `long` numeric types to `float` throughout the Minecraft codebase.

## What Does This Do?

This mod intercepts and transforms Java bytecode at runtime, converting:
- All `double` (D) operations → `float` (F) operations
- All `long` (J) values → `float` (F) values

## ⚠️ WARNING

**This mod will cause SEVERE precision loss and potential game instability!**

Floats have 7-8 significant decimal digits, while doubles have 15-16. This will affect:
- Position calculations
- Physics and movement
- Block coordinates
- Distances and angles
- Timing and animation
- Damage calculations
- And much more...

**Use only for experimental/fun purposes!**

## Requirements

- Minecraft 1.21+
- Fabric Loader 0.14.24+
- Fabric API 0.91.1+
- Java 21+

## Installation

1. Download the latest release JAR
2. Place it in your `mods` folder
3. Launch Minecraft with Fabric
4. Enjoy the chaos!

## Building from Source

```bash
# Clone the repository
git clone https://github.com/DarkTech1205/float.git
cd float

# Build the mod
./gradlew build

# The JAR will be in build/libs/
```

## Project Structure

```
float/
├── src/main/java/com/darktech/floatmod/
│   ├── FloatMod.java              # Main mod entry point
│   ├── FloatModClient.java        # Client-side initialization
│   ├── FloatTransformer.java      # Bytecode transformation logic
│   └── FloatModMixin.java         # Mixin configuration placeholder
├── src/main/resources/
│   ├── fabric.mod.json            # Fabric mod metadata
│   ├── floatmod.mixins.json       # Mixin configuration
│   └── floatmod.accesswidener     # Access widener for private fields
├── build.gradle                   # Gradle build configuration
├── gradle.properties              # Gradle properties
└── settings.gradle                # Gradle settings
```

## Technical Details

### Type Mappings

The mod maps the following bytecode operations:

| Original | Converted | Type |
|----------|-----------|------|
| DSTORE   | FSTORE    | Store Double → Store Float |
| DLOAD    | FLOAD     | Load Double → Load Float |
| LSTORE   | FSTORE    | Store Long → Store Float |
| LLOAD    | FLOAD     | Load Long → Load Float |
| DADD     | FADD      | Double Add → Float Add |
| DMUL     | FMUL      | Double Multiply → Float Multiply |
| DDIV     | FDIV      | Double Divide → Float Divide |
| DREM     | FREM      | Double Remainder → Float Remainder |
| DRETURN  | FRETURN   | Return Double → Return Float |
| LMUL     | FMUL      | Long Multiply → Float Multiply |
| LDIV     | FDIV      | Long Divide → Float Divide |
| LREM     | FREM      | Long Remainder → Float Remainder |
| LRETURN  | FRETURN   | Return Long → Return Float |

### Implementation

The mod uses:
- **Fabric Loader** for mod loading
- **Mixin** for bytecode transformation
- **Access Widener** to access private fields
- **Java 21** for compilation

## Troubleshooting

### Mod doesn't load
- Ensure you have Fabric Loader installed
- Check that Fabric API is in your mods folder
- Verify Java version is 21+

### Game crashes immediately
- This is expected behavior with all doubles/longs as floats
- Try disabling other mods to isolate issues

### Weird gameplay behavior
- That's the point! Floats have limited precision
- Players may fall through blocks
- Physics will behave strangely
- Coordinates will jitter and snap

## License

MIT License - See LICENSE file

## Author

DarkTech1205
