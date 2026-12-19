package de.bauloo.killfx;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.random.Random;
import org.joml.Vector3f;
public final class FxParticles {
    public static void spawn(MinecraftClient client,double x,double y,double z) {
        var world=client.world; if(world==null||!BaulooKillFx.CONFIG.enabled)return;
        Random random=world.random; int rgb=BaulooKillFx.CONFIG.color;
        var dust=new DustParticleEffect(new Vector3f(((rgb>>16)&255)/255f,((rgb>>8)&255)/255f,(rgb&255)/255f),1.25f);
        for(int i=0;i<32;i++) { double a=random.nextDouble()*Math.PI*2,r=0.3+random.nextDouble()*(BaulooKillFx.CONFIG.effect==2?0.9:0.55); double px=x+Math.cos(a)*r,pz=z+Math.sin(a)*r,py=y+random.nextDouble()*1.8,vx=Math.cos(a)*0.05,vz=Math.sin(a)*0.05,vy=0.04+random.nextDouble()*0.08;
            switch(BaulooKillFx.CONFIG.effect) { case 1->world.addParticle(ParticleTypes.SOUL_FIRE_FLAME,px,py,pz,vx,vy,vz); case 2->world.addParticle(ParticleTypes.CRIT,px,py,pz,vx*2,vy,vz*2); case 3->world.addParticle(ParticleTypes.HAPPY_VILLAGER,px,py,pz,vx,vy,vz); default->world.addParticle(dust,px,py,pz,vx,vy,vz); }
            if(BaulooKillFx.CONFIG.effect!=0&&i%2==0)world.addParticle(dust,px,py,pz,vx,vy,vz);
        }
    }
}
