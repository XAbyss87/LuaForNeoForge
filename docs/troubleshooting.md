# Troubleshooting

[Quickstart](usage.md) · [All LuaLib functions](lualibcore.md)

| Symptom | Check |
| --- | --- |
| `ipairs` reports `table expected, got userdata` | Pass the radius query result through `LuaLib.javaListToTable` first. |
| A callback never runs or runs on the wrong side | Check the exact callback name and the interaction that triggers it. Item callbacks default to the server. A setting in `eventSides` applies to one item callback and cannot make a server-only hook fire on the client. Block callbacks use the server. |
| An effect reports an unbound handle | Register the effect while the script loads or in `onRegisterEvent`. Resolve or use the handle after registration, such as from `onUse`. |
| An item ignores its stack limit | Use `stackSize`. When `durability` is set, the registry sets the limit to `1`. |
