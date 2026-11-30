local LuaLibCore = {}

--@param text string
LuaLibCore.log = function(text)
    API:log(text)
end

LuaLibCore.clientMessage = function(text, player)
    API.MessageInterface:clientMessage(text, player)
end

LuaLibCore.serverMessage = function(text)
    API:serverMessage(text)
end

local function validateName(name, kind)
    assert(type(name) == "string" and name ~= "", kind .. " name must be a non-empty string")
end

local function validateCallback(callback, name)
    assert(callback == nil or type(callback) == "function", name .. " must be a function or nil")
end

LuaLibCore.newItem = function(options)
    assert(type(options) == "table", "Item options must be a table")

    local name = options.name
    local onUse = options.onUse
    local onInteractLivingEntity = options.onInteractLivingEntity

    validateName(name, "Item")
    validateCallback(onUse, "onUse")
    validateCallback(onInteractLivingEntity, "onInteractLivingEntity")

    local registry = API.registryInterface
    local item = registry.registrationHandler:registerItem(name)
    if onUse or onInteractLivingEntity then
        LuaLibCore.onStartEvent(function()
            local events = registry:getItem(item).events
            if onUse then
                events:RegisterEvent("onUse", onUse)
            end
            if onInteractLivingEntity then
                events:RegisterEvent("onInteractLivingEntity", onInteractLivingEntity)
            end
        end)
    end
    return item
end

LuaLibCore.newBlock = function(options)
    assert(type(options) == "table", "Block options must be a table")

    local name = options.name
    local onPlace = options.onPlace
    local onBroken = options.onBroken
    local blockItem = options.blockItem

    validateName(name, "Block")
    validateCallback(onPlace, "onPlace")
    validateCallback(onBroken, "onBroken")
    assert(blockItem == nil or type(blockItem) == "boolean", "blockItem must be a boolean or nil")

    local registry = API.registryInterface
    local block = registry.registrationHandler:registerBlock(name, blockItem == true)
    if onPlace or onBroken then
        LuaLibCore.onStartEvent(function()
            local events = registry:getBlock(block).events
            if onPlace then
                events:RegisterEvent("onPlace", onPlace)
            end
            if onBroken then
                events:RegisterEvent("onBroken", onBroken)
            end
        end)
    end
    return block
end

LuaLibCore.newCreativeTab = function(options)
    assert(type(options) == "table", "Creative tab options must be a table")

    local name = options.name
    local title = options.title
    local icon = options.icon

    validateName(name, "Creative tab")
    assert(type(title) == "string" and title ~= "", "Creative tab title must be a non-empty string")

    local registrationHandler = API.registryInterface.registrationHandler
    if icon == nil then
        return registrationHandler:registerCreativeTab(name, title)
    end
    return registrationHandler:registerCreativeTab(name, title, icon)
end

LuaLibCore.onRegisterEvent = function(func)
   Events:RegisterEvent("onRegister", func)
end

LuaLibCore.onStartEvent = function(func)
    Events:RegisterEvent("onStart", func)
end

return LuaLibCore
