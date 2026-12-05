--- Constants

math.e = 2.71828

--- Custom functions

math.atan2 = function(y, x)
    local angle = math.atan(y, x)

    if x < 0 then
        angle = angle + math.pi
    end
    return angle
end

math.lerp = function(a, b, t)
    return a + (b - a) * t
end

math.clamp = function(value, min_value, max_value)
    return math.max(min_value, math.min(value, max_value))
end