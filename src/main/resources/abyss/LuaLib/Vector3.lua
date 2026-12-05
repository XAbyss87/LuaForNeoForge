local Vector3 = {}
Vector3.__index = Vector3

-- Weak keys let unused vectors be collected.
local instances = setmetatable({}, { __mode = "k" })

function Vector3:EnsureVector3(other)
    assert(instances[other], "Expected a Vector3")
end

function Vector3.new(x, y, z)
    local vector = setmetatable({
        x = x,
        y = y,
        z = z,
        magnitude = math.sqrt(x * x + y * y + z * z),
    }, Vector3)
    instances[vector] = true
    return vector
end

function Vector3.fromBlockPos(blockPos)
    return Vector3.new(blockPos:getX(), blockPos:getY(), blockPos:getZ())
end

function Vector3:toBlockPos()
    Vector3:EnsureVector3(self)
    return API.miscHelpersInterface:toBlockPos(self.x, self.y, self.z)
end

function Vector3:cross(other)
    self:EnsureVector3(other)
    local x = self.y * other.z - self.z * other.y
    local y = self.z * other.x - self.x * other.z
    local z = self.x * other.y - self.y * other.x

    return Vector3.new(x, y, z)
end

function Vector3:add(other)
    self:EnsureVector3(other)
    return Vector3.new(self.x + other.x, self.y + other.y, self.z + other.z)
end

function Vector3:subtract(other)
    Vector3:EnsureVector3(self)
    Vector3:EnsureVector3(other)
    return Vector3.new(self.x - other.x, self.y - other.y, self.z - other.z)
end

Vector3.__add = Vector3.add
Vector3.__sub = Vector3.subtract

function Vector3:distanceTo(other)
    Vector3:EnsureVector3(self)
    Vector3:EnsureVector3(other)
    local dx = self.x - other.x
    local dy = self.y - other.y
    local dz = self.z - other.z
    return math.sqrt(dx * dx + dy * dy + dz * dz)
end

function Vector3:dot(other)
    self:EnsureVector3(other)
    return self.x * other.x + self.y * other.y + self.z * other.z
end

return Vector3
