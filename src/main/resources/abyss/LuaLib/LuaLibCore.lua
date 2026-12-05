-- Aggregate the internal libraries into the public mod-facing interface.
local LuaLibCore = {}

for _, name in ipairs({ "LuaLibEvents", "LuaLibMessages", "LuaLibRegistries", "LuaLibMiscHelpers" }) do
    for key, value in pairs(require(name)) do
        LuaLibCore[key] = value
    end
end

return LuaLibCore
