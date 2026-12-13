# Zovrax Warmth

A client-side Fabric mod that gives an empty-handed player a natural hand-warming pose near heat sources.

## Features

- Raises both arms toward a heat source when the player is close and facing it.
- Requires both hands to be empty; holding an item suppresses the gesture.
- Recognizes campfires, lit furnaces, blast furnaces, smokers, lava, magma blocks, lit candles, torches, soul torches and lanterns.
- Adds a small side-to-side response and subtle breathing motion rather than freezing the arms in a static pose.
- Configurable detection distances in `config/zovrax-warmth.properties`.

## Default ranges

| Heat source | Distance |
| --- | ---: |
| Campfire / soul campfire | 3 blocks |
| Furnace / blast furnace / smoker (lit) | 2 blocks |
| Lava / fire | 2 blocks |
| Magma block | 2 blocks |
| Lit candle | 1 block |
| Torch / soul torch | 1 block |
| Lantern / soul lantern | 1 block |

## Requirements

- Minecraft Java Edition 1.21.10
- Fabric Loader 0.17.3 or newer
- Fabric API 0.138.4+1.21.10
- Java 21

The mod is client-only. It does not add blocks, items, recipes or server requirements.

## Installation

Build the mod and put the resulting `zovrax-warmth-0.1.0.jar` in the Minecraft `mods` folder alongside Fabric API.

## Configuration

The config file is created on first launch at `config/zovrax-warmth.properties`. Distances are measured in blocks and clamped to 0–8. Set a distance to `0` to disable that heat-source group.

```properties
campfireDistance=3.0
furnaceDistance=2.0
lavaDistance=2.0
magmaDistance=2.0
candleDistance=1.0
torchDistance=1.0
lanternDistance=1.0
minimumFacingDot=0.25
```

Restart the client after editing the file.

## Build

From this directory, with JDK 21 installed:

```sh
gradle build
```

The distributable JAR is written to `build/libs/zovrax-warmth-0.1.0.jar`.

## Verification status

This is an initial development implementation. CI compilation and runtime gameplay verification are still required before publishing a downloadable release. The repository listing therefore intentionally has `status: development` and an empty `releases` array.

## License

MIT.
