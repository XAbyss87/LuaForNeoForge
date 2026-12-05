-- Provides persistent, isolated Lua environments for individual mods.

local environments = {}

local moduleSources = {
    LuaLibCore        = LuaLibCoreSource,
    LuaLibEvents      = LuaLibEventsSource,
    LuaLibMessages    = LuaLibMessagesSource,
    LuaLibRegistries  = LuaLibRegistriesSource,
    LuaLibMiscHelpers = LuaLibMiscHelpersSource,
    Vector3          = Vector3Source,
}

LuaLibCoreSource = nil
LuaLibEventsSource = nil
LuaLibMessagesSource = nil
LuaLibRegistriesSource = nil
LuaLibMiscHelpersSource = nil
Vector3Source = nil

-- Language primitives available to mods.
local safeFunctions = {
    assert   = assert,
    error    = error,
    ipairs   = ipairs,
    next     = next,
    pairs    = pairs,
    pcall    = pcall,
    select   = select,
    tonumber = tonumber,
    tostring = tostring,
    type     = type,
    unpack   = unpack,
    xpcall   = xpcall,
}

-- Create an independent copy of a library.
local function copyLibrary(source, excluded)
    local copy = {}

    for key, value in pairs(source) do
        if not excluded or not excluded[key] then
            copy[key] = value
        end
    end

    return copy
end

-- Create a module loader with a private cache for each environment.
local function createRequire(env)
    local loaded = {}

    return function(moduleName)
        local source = moduleSources[moduleName]

        if not source then
            error("Module is not available: " .. tostring(moduleName), 2)
        end

        if loaded[moduleName] ~= nil then
            return loaded[moduleName]
        end

        local chunk, err = loadstring(source, "@" .. moduleName)

        if not chunk then
            error(err, 2)
        end

        local moduleEnv = env

        -- Vector3 requires metatable access for operator overloading.
        if moduleName == "Vector3" then
            moduleEnv = setmetatable({
                setmetatable = setmetatable,
            }, {
                __index = env,
            })
        end

        setfenv(chunk, moduleEnv)

        -- Prevent recursive module loading.
        loaded[moduleName] = true

        local ok, result = pcall(chunk)

        if not ok then
            loaded[moduleName] = nil
            error(result, 2)
        end

        if result == nil then
            result = true
        end

        loaded[moduleName] = result

        return result
    end
end

-- Create and register a persistent mod environment.
local function createEnvironment(modId)
    local env = copyLibrary(safeFunctions)

    env.math   = copyLibrary(math)
    env.string = copyLibrary(string, { dump = true })
    env.table  = copyLibrary(table)
    env.Events = Events

    env._G = env
    env.require = createRequire(env)

    environments[modId] = env

    return env
end

-- Load a script into its mod's persistent environment.
function LoadMod(modId, modBus, source, APIInstance)
    local env = environments[modId] or createEnvironment(modId)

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

-- Invoke a global function belonging to a mod.
function CallMod(modId, functionName, ...)
    local env = assert(environments[modId], "Mod not found")
    local fn = rawget(env, functionName)

    assert(type(fn) == "function", "Function not found")

    return fn(...)
end