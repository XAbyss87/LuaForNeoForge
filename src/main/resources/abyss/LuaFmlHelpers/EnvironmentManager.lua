-- Helper script to allow mods to share their own environment and globals

local environments = {}
local luaLibCoreSource = LuaLibCoreSource
local globalRequire = require
local luaLibCoreName = "LuaLibCore"

LuaLibCoreSource = nil

local function loadLuaLibCore(environment)
    local chunk, err = loadstring(luaLibCoreSource, "@LuaLibCore")
    if not chunk then error(err) end

    setfenv(chunk, environment)
    local module = chunk()
    if module == nil then return true end
    return module
end

package.preload[luaLibCoreName] = function()
    return loadLuaLibCore(_G)
end
package.loaded[luaLibCoreName] = nil

local function createEnvironment(modId)
    local env = {}
    local luaLibCoreLoaded = false
    local luaLibCore

    env._G = env
    env.require = function(moduleName)
        if moduleName ~= luaLibCoreName then
            return globalRequire(moduleName)
        end

        if luaLibCoreLoaded then
            return luaLibCore
        end

        luaLibCoreLoaded = true
        luaLibCore = true
        local ok, module = pcall(loadLuaLibCore, env)
        if not ok then
            luaLibCoreLoaded = false
            luaLibCore = nil
            error(module, 2)
        end

        luaLibCore = module
        return module
    end

    setmetatable(env, {
        __index = _G,
    })

    environments[modId] = env
    return env
end

function LoadMod(modId, modBus, source, APIInstance)
    local env = environments[modId]

    if not env then
        env = createEnvironment(modId)
    end

    env.API = APIInstance
    env.MOD_ID = modId

    if string.byte(source, 1) == 27 then
        error("Binary Lua chunks are not supported", 2)
    end

    local chunk, err = loadstring(source, modId)
    assert(chunk, err)
    setfenv(chunk, env)
    chunk()
end

function CallMod(modId, functionName, ...)
    local env = assert(environments[modId], "Mod not found")

    local fn = rawget(env, functionName)
    assert(type(fn) == "function", "Function not found")

    return fn(...)
end