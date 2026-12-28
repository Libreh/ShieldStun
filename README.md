# Shield Stun (Fabric)

Server-side Fabric mod that adds Paper's shield stunning.

Blocking a hit in vanilla gives you invulnerability frames, so you can't be hit again right after your shield gets disabled ([MC-268147](https://bugs.mojang.com/browse/MC/issues/MC-268147)). This mod removes those frames, just like Paper's [`skip-vanilla-damage-tick-when-shield-blocked`](https://docs.papermc.io/paper/reference/global-configuration/#unsupported_settings_skip_vanilla_damage_tick_when_shield_blocked) setting.

This was originally a CraftBukkit bug ([SPIGOT-7365](https://hub.spigotmc.org/jira/browse/SPIGOT-7365)) which Paper inherited through Spigot. It was fixed in Paper 1.20.5 but added back as an "unsupported" setting in Paper 1.20.6.

## Configuration

The config file is located at `config/shieldstun.json`.
```json
{
  "enable_stuns": true
}
```

## Commands and permissions

| Command             | Permission                   | Description        |
|---------------------|------------------------------|--------------------|
| /shieldstun         | everyone                     | About info         |
| /shieldstun reload  | shieldstun.reload (or op 3)  | Reloads the config |
| /shieldstun status  | shieldstun.status            | Get stun status    |
| /shieldstun enable  | shieldstun.enable (or op 3)  | Enable the mod     |
| /shieldstun disable | shieldstun.disable (or op 3) | Disable the mod    |

## What this mod doesn't do

It doesn't work on fake players like the ones from [Carpet](https://github.com/gnembon/fabric-carpet) or [HeroBot](https://modrinth.com/mod/herobot). If you're using [CarpetPvP](https://github.com/TheobaldTheBird/CarpetPVP), run `/carpet shieldStunning true` and click `[Change permanently?]` if you want it to stay on. For HeroBot, run `/herobot shieldStunning true perm`.

It also doesn't let your client (Minecraft instance) stun on Paper servers that don't have stunning enabled.
