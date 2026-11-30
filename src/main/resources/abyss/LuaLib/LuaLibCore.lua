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

    return API.registryInterface.registrationHandler:registerItem(name, onUse, onInteractLivingEntity)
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

    return API.registryInterface.registrationHandler:registerBlock(name, blockItem == true, onPlace, onBroken)
end

LuaLibCore.onRegisterEvent = function(func)
   Events:RegisterEvent("onRegister", func)
end

LuaLibCore.onStartEvent = function(func)
    Events:RegisterEvent("onStart", func)
end

return LuaLibCore
