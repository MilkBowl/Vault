# Vault for Paper 26.3

This port of [MilkBowl/Vault 1.7.3](https://github.com/MilkBowl/Vault/releases/tag/1.7.3) targets Paper 26.3 and Java 25. The plugin identifier is `Vault`, and the Economy, Permission and Chat API packages remain under `net.milkbowl.vault`.

## Installation

1. Stop the server and keep a copy of the current Vault JAR if one is installed.
2. Put `Vault-1.7.3-paper26.3.1.jar` in the server's `plugins` directory. Keep only one plugin that provides Vault.
3. Use an economy provider compatible with your server and the standard Vault API. After startup, run `vault-info` in the console to see the registered provider.

Vault's own permissions fallback uses Bukkit permissions. Economy and chat support depend on the providers you install. The optional adapters from 1.7.3 remain in the source. Check the compatibility of their corresponding plugins separately.

## Build and verification

Use JDK 25 and run `./gradlew clean build` on Linux or `gradlew.bat clean build` on Windows. The JAR is written to `build/libs/`. The build compiles against Paper API 26.3 build 277. MockBukkit tests verify plugin enable and disable, the default permissions service, an externally registered economy provider, balance lookup and `vault-info`.

The `api/` directory contains the unchanged upstream VaultAPI 1.7 sources from commit [68f14ec](https://github.com/MilkBowl/VaultAPI/tree/68f14eca202d9b7f1a0fe5a4dcfcfbe26d4a6a40). The optional provider libraries are used at compile time. The release JAR ships Vault and VaultAPI.

The port omits the upstream CurseForge update check and telemetry. Follow releases in this fork for updates. Server builds and third-party providers beyond the test harness are separate compatibility checks.

## License

Vault and VaultAPI retain their original LGPL-3.0-or-later notices. See [Vault license](license.txt) and [VaultAPI license](api/license.txt). The original Vault README is available with the [upstream 1.7.3 source](https://github.com/MilkBowl/Vault/tree/1.7.3).
