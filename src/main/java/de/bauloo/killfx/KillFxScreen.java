package de.bauloo.killfx;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
public final class KillFxScreen extends Screen {
    private static final String[] EFFECTS={"AURORA BURST","SOULFIRE","STAR SHATTER","PIXEL BLOOM"};
    private static final int[] COLORS={0x55D9FF,0xB66DFF,0xFF526F,0x67FFB2,0xFFFFFF,0xFFB84D};
    private int left,top,panelW,panelH;
    public KillFxScreen(){super(Text.literal("zR1erverse Kill Effect"));}
    @Override protected void init(){
        panelW=Math.min(720,width-36);panelH=Math.min(430,height-32);left=(width-panelW)/2;top=(height-panelH)/2;
        addDrawableChild(ButtonWidget.builder(label(BaulooKillFx.CONFIG.enabled?"AN":"AUS"),b->{BaulooKillFx.CONFIG.enabled=!BaulooKillFx.CONFIG.enabled;b.setMessage(label(BaulooKillFx.CONFIG.enabled?"AN":"AUS"));save();}).dimensions(left+panelW-130,top+48,100,24).build());
        addDrawableChild(ButtonWidget.builder(label("‹"),b->{BaulooKillFx.CONFIG.effect=Math.floorMod(BaulooKillFx.CONFIG.effect-1,4);save();}).dimensions(left+28,top+184,42,28).build());
        addDrawableChild(ButtonWidget.builder(label("›"),b->{BaulooKillFx.CONFIG.effect=(BaulooKillFx.CONFIG.effect+1)%4;save();}).dimensions(left+panelW-70,top+184,42,28).build());
        for(int i=0;i<COLORS.length;i++){final int index=i;addDrawableChild(ButtonWidget.builder(label("●"),b->{BaulooKillFx.CONFIG.color=COLORS[index];save();}).dimensions(left+42+i*55,top+292,42,30).build());}
        addDrawableChild(ButtonWidget.builder(label("DECKKRAFT −"),b->{BaulooKillFx.CONFIG.opacity=Math.max(40,BaulooKillFx.CONFIG.opacity-25);save();}).dimensions(left+42,top+346,124,24).build());
        addDrawableChild(ButtonWidget.builder(label("DECKKRAFT +"),b->{BaulooKillFx.CONFIG.opacity=Math.min(255,BaulooKillFx.CONFIG.opacity+25);save();}).dimensions(left+176,top+346,124,24).build());
        addDrawableChild(ButtonWidget.builder(label("FERTIG"),b->close()).dimensions(left+panelW-134,top+panelH-38,104,24).build());
    }
    private static Text label(String s){return Text.literal(s);} private static void save(){BaulooKillFx.CONFIG.save();}
    @Override public void render(DrawContext ctx,int mouseX,int mouseY,float delta){
        ctx.fill(0,0,width,height,0x663B3045);ctx.fill(left-1,top-1,left+panelW+1,top+panelH+1,0x66D9FAFF);ctx.fill(left,top,left+panelW,top+panelH,(BaulooKillFx.CONFIG.opacity<<24)|0x171923);ctx.fill(left,top,left+panelW,top+38,0xAA292633);
        ctx.drawText(textRenderer,"zR1erverse Kill Effect",left+18,top+14,0xFFFFFFFF,false);ctx.drawText(textRenderer,"DEIN EFFEKT",left+27,top+76,0xFFBFC8D8,false);ctx.fill(left+20,top+103,left+panelW-20,top+104,0x5577DFFF);ctx.fill(left+22,top+122,left+panelW-22,top+270,0x5531394A);
        int c=0xFF000000|BaulooKillFx.CONFIG.color;for(int i=0;i<10;i++){double a=i*Math.PI/5;int x=left+panelW/2+(int)(Math.cos(a)*(50+(i%2)*13)),y=top+192+(int)(Math.sin(a)*(35+(i%2)*9));ctx.fill(x-3,y-3,x+3,y+3,c);}
        ctx.drawCenteredTextWithShadow(textRenderer,EFFECTS[BaulooKillFx.CONFIG.effect],left+panelW/2,top+174,0xFFFFFFFF);ctx.drawCenteredTextWithShadow(textRenderer,"VORSCHAU",left+panelW/2,top+236,0xFFCBD3E2);ctx.drawText(textRenderer,"FARBE",left+26,top+276,0xFFFFFFFF,false);ctx.drawText(textRenderer,"Deckkraft: "+BaulooKillFx.CONFIG.opacity+"/255",left+320,top+352,0xFFCBD3E2,false);
        super.render(ctx,mouseX,mouseY,delta);
    }
    @Override public boolean shouldPause(){return false;} @Override public void close(){save();super.close();}
}
