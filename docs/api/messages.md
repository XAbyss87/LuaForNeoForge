# Messages and logging

[All LuaLib functions](../lualibcore.md)

## Messages and logging

All three functions return no value.

| Function | Arguments in order | Effect |
| --- | --- | --- |
| `log(text)` | string | Logs at INFO through the provider logger |
| `clientMessage(text, player)` | string, `Player` | Sends a literal chat message to the supplied player |
| `serverMessage(text)` | string | Sends a system message to the server. Has no effect when no server is available. |

Implementation · [Lua message wrappers](../../src/main/resources/abyss/LuaLib/LuaLibMessages.lua), [message API](../../src/main/code/abyss/api/MessageInteraface.kt), [logging API](../../src/main/code/abyss/api/LuaAPI.kt).
