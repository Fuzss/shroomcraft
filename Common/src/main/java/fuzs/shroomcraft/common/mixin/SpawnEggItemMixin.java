package fuzs.shroomcraft.common.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import fuzs.shroomcraft.common.init.ModEntityTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.TypedEntityData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SpawnEggItem.class)
abstract class SpawnEggItemMixin extends Item {

    public SpawnEggItemMixin(Properties properties) {
        super(properties);
    }

    @ModifyReturnValue(method = "spawnsEntity", at = @At("TAIL"))
    private static boolean spawnsEntity(boolean spawnsEntity, ItemStack itemStack, EntityType<?> type) {
        return spawnsEntity
                || TypedEntityData.getType(itemStack) == EntityTypes.MOOSHROOM && type == ModEntityTypes.MOOSHROOM.value();
    }
}
