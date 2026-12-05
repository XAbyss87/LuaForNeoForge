local LuaLibMessages = {}

--@param text string
LuaLibMessages.log = function(text)
    API:log(text)
end

LuaLibMessages.clientMessage = function(text, player)
    API.MessageInterface:clientMessage(text, player)
end

LuaLibMessages.serverMessage = function(text)
    API:serverMessage(text)
end

return LuaLibMessages
