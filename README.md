# RoboMod (Fabric, Minecraft 1.21.11)

**Status: not yet compiled or play-tested.** Expect that the first build may show errors.

## Build (no installs, using GitHub)
1. Create a new GitHub repository and upload everything in this folder, including the hidden `.github` folder.
   If the upload skips it, use Add file > Create new file, name it `.github/workflows/build.yml` and paste the contents.
2. Open the Actions tab and wait for the build.
3. Download `robomod-jar` from the finished run and unzip it.

## Build (on your PC)
Install JDK 21 and Gradle 9.2.1, then run `gradle build`. The jar is in `build/libs` (not the `-sources` one).

## Install
Install Fabric Loader for 1.21.11, then put the jar and Fabric API in your `mods` folder.

## What's in it
| Robot | Attack |
|---|---|
| Laser Bot | charges, then fires a red laser that burns |
| Bomber Bot | runs up, flashes, explodes |
| Ray Bot | purple gravity ray that slows and pulls you |
| Titan Bot (500 HP) | laser sweep, sonic cannon, shockwave (jump it), summons; faster below half health |

Items: Laser Blaster, Ray Staff, Titan Blade (right click for shockwave), Titan Beacon (summons the boss), Scrap, Titan Core (trophy).

## Find it in game
`/locate structure robomod:robot_factory` and `/locate structure robomod:titan_arena` (new chunks only).
