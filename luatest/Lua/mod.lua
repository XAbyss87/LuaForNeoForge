local LuaLib = require("LuaLibCore")

LuaLib.onRegisterEvent(function()

    LuaLib.newCreativeTab{
        name = "luatesttab",
        title = "Lua Test Tab"
    }

    local testsound = LuaLib.newSound { name = "testsound" }

    local testparticle = LuaLib.newParticle {
        name = "test",
        scale = 8
    }

    LuaLib.newItem {
        name = "ruby",
        stackSize = 1,
        onUse = function(level, player, hand)
            local playerPos = LuaLib.getEntityPosition(player)

            LuaLib.playSound {
                sound = testsound,
                level = level,
                position = playerPos
            }

            local entities = LuaLib.javaListToTable(LuaLib.getEntitiesInRadiusFromEntity(player, 16))
            for _, entity in ipairs(entities) do
                LuaLib.spawnParticle {
                    particle = testparticle,
                    level = level,
                    position = LuaLib.getEntityPosition(entity)
                }
                entity:kill()
            end
        end
    }
end)
