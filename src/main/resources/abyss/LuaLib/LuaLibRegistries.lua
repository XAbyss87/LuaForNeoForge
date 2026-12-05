local LuaLibEvents = require("LuaLibEvents")
local LuaLibRegistries = {}

local function AddEventListenerIfValid(eventName, funcRef, preferredClientSide, registeredObject)
    if funcRef ~= nil then
        registeredObject.events:RegisterEvent(eventName, preferredClientSide == true, funcRef)
    end
end

LuaLibRegistries.newItem = function(options)
    assert(type(options) == "table", "Item options must be a table")

    local item = API.registryInterface:item(options)

    LuaLibEvents.onStartEvent(function()
        local itemClass = API.registryInterface:getItem(item)
        local eventSides = options.eventSides or {}
        AddEventListenerIfValid("onUse", options.onUse, eventSides.onUse, itemClass)
        AddEventListenerIfValid("onUseOnBlock", options.onUseOnBlock, eventSides.onUseOnBlock, itemClass)
        AddEventListenerIfValid("onHitEntity", options.onHitEntity, eventSides.onHitEntity, itemClass)
        AddEventListenerIfValid("onInteractLivingEntity", options.onInteractLivingEntity, eventSides.onInteractLivingEntity, itemClass)
    end)

    return item
end

LuaLibRegistries.newBlock = function(options)
    assert(type(options) == "table", "Block options must be a table")


    local block = API.registryInterface:block(options)

    LuaLibEvents.onStartEvent(function()
        local blockClass = API.registryInterface:getBlock(block)
        AddEventListenerIfValid("onPlace", options.onPlace, false, blockClass)
        AddEventListenerIfValid("onBroken", options.onBroken, false, blockClass)
        AddEventListenerIfValid("onUseWithoutItem", options.onUseWithoutItem, false, blockClass)
        AddEventListenerIfValid("onPlayerWillDestroy", options.onPlayerWillDestroy, false, blockClass)
    end)

    return block
end

LuaLibRegistries.newCreativeTab = function(options)
    assert(type(options) == "table", "Creative tab options must be a table")

    API.registryInterface:creativeTab(options.name, options.title, options.icon)

end

LuaLibRegistries.newSound = function(options)
    assert(type(options) == "table", "Sound options must be a table")

    if options.range == nil then
        return API.registryInterface:variableRangeSound(options.name)
    end
    return API.registryInterface:fixedRangeSound(options.name, options.range)
end

LuaLibRegistries.newParticle = function(options)
    assert(type(options) == "table", "Particle options must be a table")
    local scale = options.scale
    if scale == nil then scale = 1 end
    assert(type(scale) == "number", "Particle scale must be a number")
    return API.registryInterface:simpleParticle(options.name, options.limiter == true, scale)
end

return LuaLibRegistries
