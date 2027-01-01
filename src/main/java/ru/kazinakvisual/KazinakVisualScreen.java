package ru.kazinakvisual;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import java.util.List;
public final class KazinakVisualScreen extends Screen {
 private static final List<String> CATEGORIES=List.of("Combat","Visuals","Movement","Player","CrystalCraft","Interface");
 private String category="Visuals",selected="FullBright"; private int px,py,pw=520,ph=310; private List<String> shown=List.of();
 public KazinakVisualScreen(){super(Text.literal("KazinakVisual"));}
 @Override protected void init(){clearChildren();px=(width-pw)/2;py=(height-ph)/2;int y=py+58;
 for(String c:CATEGORIES){addDrawableChild(ButtonWidget.builder(Text.literal(c),b->{category=c;shown=modules();selected=shown.get(0);clearAndInit();}).dimensions(px+12,y,112,22).build());y+=27;}
 shown=modules();int my=py+58;for(String m:shown){final String n=m;addDrawableChild(ButtonWidget.builder(Text.literal((n.equals(selected)?"◆ ":"")+n+" ["+(ModuleConfig.enabled(n)?"ON":"OFF")+"]"),b->{selected=n;ModuleConfig.toggle(n);clearAndInit();}).dimensions(px+140,my,170,22).build());my+=27;if(my>py+ph-38)break;}
 addDrawableChild(ButtonWidget.builder(Text.literal("Close"),b->close()).dimensions(px+pw-88,py+ph-30,76,20).build());}
 private List<String> modules(){return switch(category){
 case "Combat"->List.of("HitSound","TargetHUD","CPS","ArmorHUD","TotemCounter","PotionHUD","Crosshair","HitParticles");
 case "Visuals"->List.of("FullBright","ChinaHat","Wings","Trails","CustomFog","NameTags","ItemPhysics","DamageParticles");
 case "Movement"->List.of("Sprint","AutoJump","Freelook","Zoom","ToggleSneak");
 case "Player"->List.of("AutoTotem","AutoArmor","InventoryHUD","Coordinates","Speedometer","PingDisplay","FPSDisplay");
 case "CrystalCraft"->List.of("AutoZaxod","ServerInfo","AutoMessage","ServerSwitcher");
 default->List.of("Theme","HUD Editor","Search","Keybinds","Reset Settings");};}
 @Override public void renderBackground(DrawContext c,int mx,int my,float d){}
 @Override public void render(DrawContext c,int mx,int my,float d){c.fill(0,0,width,height,0x66000000);px=(width-pw)/2;py=(height-ph)/2;c.fill(px,py,px+pw,py+ph,0xB8000000);c.fill(px,py,px+pw,py+38,0xA0000000);c.fill(px,py,px+4,py+ph,0xFF9B59D0);c.drawText(textRenderer,"KazinakVisual",px+16,py+14,0xFFFFFFFF,true);c.drawText(textRenderer,"CATEGORIES",px+16,py+45,0xFFB7AFC0,false);c.drawText(textRenderer,"MODULES",px+144,py+45,0xFFB7AFC0,false);c.fill(px+322,py+54,px+pw-12,py+ph-40,0xA0000000);c.drawText(textRenderer,selected,px+334,py+68,0xFFFFFFFF,true);c.drawText(textRenderer,"LMB: toggle",px+334,py+100,0xFFE0D5E8,false);c.drawText(textRenderer,"RMB: settings",px+334,py+118,0xFFE0D5E8,false);c.drawText(textRenderer,"Status: "+(ModuleConfig.enabled(selected)?"ON":"OFF"),px+334,py+150,0xFFE0D5E8,false);c.drawText(textRenderer,"Opacity: "+ModuleConfig.opacity(selected)+"%",px+334,py+170,0xFFB7AFC0,false);c.drawText(textRenderer,"Scale: "+ModuleConfig.scale(selected)+"%",px+334,py+190,0xFFB7AFC0,false);super.render(c,mx,my,d);}
 @Override public boolean mouseClicked(net.minecraft.client.gui.Click click,boolean doubled){double x=click.x(),y=click.y();if(click.button()==1&&x>=px+140&&x<=px+310){int i=(int)((y-(py+58))/27.0);if(i>=0&&i<shown.size()&&i<9){selected=shown.get(i);if(client!=null)client.setScreen(new ModuleSettingsScreen(this,selected));return true;}}return super.mouseClicked(click,doubled);}
 @Override public boolean shouldPause(){return false;}
}