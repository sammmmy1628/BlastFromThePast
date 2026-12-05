package net.sammmmy1628.blastfromthepast.misc;

import net.sammmmy1628.blastfromthepast.BlastFromThePast;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BFTPEntityDataSerializers
{
	public static final DeferredRegister<EntityDataSerializer<?>> ENTITY_DATA_SERIALIZERS = DeferredRegister.create(ForgeRegistries.Keys.ENTITY_DATA_SERIALIZERS, BlastFromThePast.MOD_ID);
	
	public static final RegistryObject<EntityDataSerializer<Vec3>> VEC3 = ENTITY_DATA_SERIALIZERS.register("vec3", () -> EntityDataSerializer.simple(BFTPEntityDataSerializers::writeVec3, BFTPEntityDataSerializers::readVec3));
	
	public static void writeVec3(FriendlyByteBuf buf, Vec3 vec3)
	{
		buf.writeDouble(vec3.x);
		buf.writeDouble(vec3.y);
		buf.writeDouble(vec3.z);
	}
	
	public static Vec3 readVec3(FriendlyByteBuf buf)
	{
		return new Vec3(buf.readDouble(), buf.readDouble(), buf.readDouble());
	}
}