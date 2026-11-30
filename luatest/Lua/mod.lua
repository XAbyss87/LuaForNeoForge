local LuaLib = require("LuaLibCore")

LuaLib.onRegisterEvent(function()
    local ruby = LuaLib.newItem {
        name = "ruby",
        onInteractLivingEntity = function(stack, player, interactionTarget, hand)
            local targetName = interactionTarget:getName():getString()
            LuaLib.clientMessage(targetName, player)
        end
    }
end)