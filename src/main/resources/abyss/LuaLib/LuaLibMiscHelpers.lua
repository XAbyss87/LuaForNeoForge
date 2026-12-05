local Vector3 = require("Vector3")
local LuaLibMiscHelpers = {}

-- Returns the same entity if it is a player, otherwise nil.
LuaLibMiscHelpers.getPlayerFromEntity = function(entity)
    return API.miscHelpersInterface:getPlayerFromEntity(entity)
end

-- Returns an entity's name as plain text, or nil for a non-entity.
LuaLibMiscHelpers.getEntityName = function(entity)
    return API.miscHelpersInterface:getEntityName(entity)
end

LuaLibMiscHelpers.getEntityPosition = function(entity)
    local position = API.miscHelpersInterface:getEntityPosition(entity)
    if position == nil then return nil end
    return Vector3.new(position.x, position.y, position.z)
end

LuaLibMiscHelpers.getEntityLevel = function(entity)
    return API.miscHelpersInterface:getEntityLevel(entity)
end

LuaLibMiscHelpers.fromBlockPos = Vector3.fromBlockPos
LuaLibMiscHelpers.toBlockPos = Vector3.toBlockPos

LuaLibMiscHelpers.getEntityTypeId = function(entity)
    return API.miscHelpersInterface:getEntityTypeId(entity)
end

LuaLibMiscHelpers.getItemIdFromStack = function(stack)
    return API.miscHelpersInterface:getItemIdFromStack(stack)
end

LuaLibMiscHelpers.getItemStackByName = function(name)
    if type(name) ~= "string" then return nil end
    return API.miscHelpersInterface:getItemStackByName(name)
end

LuaLibMiscHelpers.getBlockIdFromState = function(state)
    return API.miscHelpersInterface:getBlockIdFromState(state)
end

LuaLibMiscHelpers.playSound = function(options)
    assert(type(options) == "table", "Sound playback options must be a table")
    assert(options.sound ~= nil, "Sound playback requires a sound handle")
    assert(options.level ~= nil, "Sound playback requires a level")

    local position = options.position
    Vector3:EnsureVector3(position)
    local volume = options.volume
    local pitch = options.pitch
    API.soundInterface:playSound(options.sound, options.level, position.x, position.y, position.z,
        volume == nil and 1.0 or volume, pitch == nil and 1.0 or pitch)
end

LuaLibMiscHelpers.getEntitiesInRadius = function(blockPos, level, radius)
    return API.miscHelpersInterface:getEntitiesInRadius(blockPos, level, radius)
end

LuaLibMiscHelpers.getEntitiesInRadiusFromEntity = function(entity, radius)
    return API.miscHelpersInterface:getEntitiesInRadius(entity, radius)
end

-- Copies a Java List into a 1-based Lua table. Null elements become holes.
LuaLibMiscHelpers.javaListToTable = function(list)
    return API.miscHelpersInterface.javaListToTable(list)
end

LuaLibMiscHelpers.spawnParticle = function(options)
    assert(type(options) == "table", "Particle spawn options must be a table")
    assert(options.particle ~= nil, "Particle spawning requires a particle handle")
    assert(options.level ~= nil, "Particle spawning requires a level")

    local position = options.position
    Vector3:EnsureVector3(position)

    API.particleInterface:spawnParticle(
        options.particle,
        options.level,
        position.x, position.y, position.z,
        options.count or 1,
        options.xOffset or 0.0,
        options.yOffset or 0.0,
        options.zOffset or 0.0,
        options.speed or 0.0,
        options.clientSide == true
    )
end

return LuaLibMiscHelpers
