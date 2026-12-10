package com.Harbinger.Spore.Sentities.Matriarch;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.neoforged.neoforge.entity.PartEntity;


public class MatriarchMultipart extends PartEntity<Matriarch> {
    public final Matriarch parentMob;
    public final String name;
    protected final EntityDimensions size;
    public MatriarchMultipart(Matriarch parent, String name, float s , float s2) {
        super(parent);
        this.size = EntityDimensions.scalable(s, s2);
        this.refreshDimensions();
        this.parentMob = parent;
        this.name = name;
    }


    public String getNameId(){return name;}

    @Override
    protected void readAdditionalSaveData(CompoundTag p_20052_) {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag p_20139_) {

    }

    boolean canBeHit(){
        boolean value = false;
        com.Harbinger.Spore.Sentities.Matriarch.MatriarchMultipart[] multiparts = parentMob.getMatriarchBody().getHitboxes();
        for(com.Harbinger.Spore.Sentities.Matriarch.MatriarchMultipart multipart : multiparts){
            if (multipart.equals(this)){
                value = true;
                break;
            }
        }
        return value;
    }

    public boolean isPickable() {
        if (canBeHit()){
            return parentMob.getHeatOpening();
        }
        return true;
    }

    public boolean is(Entity entity) {
        return this == entity || this.parentMob == entity;
    }

    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        throw new UnsupportedOperationException();
    }

    public EntityDimensions getDimensions(Pose p_31023_) {
        return this.size;
    }

    public boolean shouldBeSaved() {
        return false;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() == this.parentMob){
            return false;
        }
        parentMob.hurt(this,source, amount);
        return !this.isInvulnerableTo(source) && this.parentMob.hurt(source, amount);
    }
}
