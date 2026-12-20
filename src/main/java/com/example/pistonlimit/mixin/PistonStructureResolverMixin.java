package com.example.pistonlimit.mixin;

import com.example.pistonlimit.PistonLimitClient;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(PistonStructureResolver.class)
public class PistonStructureResolverMixin {
    @ModifyConstant(method = {"addBlockLine", "addBranchingBlocks"}, constant = @Constant(intValue = 12), require = 0)
    private int pistonlimit$limit(int original) {
        return PistonLimitClient.LIMIT;
    }
}
