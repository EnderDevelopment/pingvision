# Ping HUD

Ping HUD is a Minecraft mod for Fabric that displays your current network latency (ping) as a small indicator in the top right corner of the screen. It reads the same latency value shown in the player list (Tab) and renders it in milliseconds on a translucent background so it stays readable in any world. The mod is entirely client-side, so it does not need to be installed on the server you connect to, and it updates the displayed value twice per second. It works on multiplayer servers and LAN worlds, and it automatically hides itself when the GUI is hidden (F1) or when there is no connection data available.

## Install

1. Install the Fabric Loader for Minecraft 1.21.11 (Java 21 is required).
2. Download Fabric API and place it in your `mods` folder.
3. Download the Ping HUD mod jar and place it in the same `mods` folder.
4. Launch Minecraft with the Fabric profile: the ping indicator appears automatically in the top right corner whenever you join a server or LAN world.

## Use

1. Join any multiplayer server or LAN world.
2. Look at the top right corner of the screen: your ping is shown in milliseconds (for example, `42 ms`) on a small translucent background.
3. The value refreshes every 500 milliseconds and matches the latency shown in the player list (Tab).
4. Press F1 to hide the GUI; the ping indicator is hidden along with it.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/b633f59e-52ea-4ab4-acf5-21e99f09f948?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=b633f59e-52ea-4ab4-acf5-21e99f09f948
