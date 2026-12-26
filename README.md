# Inscribe

Transfer selected enchantments from equipment into a book, then apply enchanted books through inventory clicks.

## Requirements

- Minecraft 26.1 through 26.4.1 on Spigot, Paper, or Folia.
- Java 25 or newer.
- Network access for dependency downloads on the first start.
- Vault and an economy provider, only for money prices.

## Install

1. Stop the server and back up its worlds and plugin data.
2. Place `Inscribe.jar` in `plugins/`, replacing the previous jar.
3. Start the server, check `/ins status`, and open `/ins config` to review the settings.

See the [wiki](https://docs.volmitsoftware.com/inscribe), [configuration reference](https://docs.volmitsoftware.com/inscribe/03-configuration), and [commands and permissions](https://docs.volmitsoftware.com/inscribe/04-commands-permissions).

## Build

Use Java 25 (on Windows, `.\gradlew.bat build`):

```bash
git clone https://github.com/VolmitSoftware/Inscribe.git
cd Inscribe
./gradlew build
```

The build stages the verified distribution as `../BUILDS/Inscribe.jar`. Override the staging directory with `-PbuildsDirectory=<path>`. A `VolmLib` checkout beside this folder is used when its `volmLibVersion` is the same as in `gradle.properties` here; another version stops the build. `-PuseLocalVolmLib=false` takes the published VolmLib.
