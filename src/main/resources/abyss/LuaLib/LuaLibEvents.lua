local LuaLibEvents = {}

LuaLibEvents.onRegisterEvent = function(func)
   Events:RegisterEvent("onRegister", false, func)
end

LuaLibEvents.onStartEvent = function(func)
    Events:RegisterEvent("onStart", false, func)
end

return LuaLibEvents
