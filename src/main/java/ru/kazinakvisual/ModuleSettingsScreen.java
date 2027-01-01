package ru.kazinakvisual;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
public final class ModuleSettingsScreen extends Screen {
 private final Screen parent; private final String module;
 public ModuleSettingsScreen(Screen parent,String module){super(Text.literal(module+" settings"));this.parent=parent;this.module=module;}
 @Override protected void init(){int x=width/2-115,y=height/2-70;
 addDrawableChild(ButtonWidget.builder(Text.literal("Enabled: "+(ModuleConfig.enabled(module)?"ON":"OFF")),b->{ModuleConfig.toggle(module);clearAndInit();}).dimensions(x,y,230,22).build());
 addDrawableChild(ButtonWidget.builder(Text.literal("Opacity: "+ModuleConfig.opacity(module)+"%"),b->{ModuleConfig.opacityNext(module);clearAndInit();}).dimensions(x,y+30,230,22).build());
 addDrawableChild(ButtonWidget.builder(Text.literal("Scale: "+ModuleConfig.scale(module)+"%"),b->{ModuleConfig.scaleNext(module);clearAndInit();}).dimensions(x,y+60,230,22).build());
 addDrawableChild(ButtonWidget.builder(Text.literal("Mode: "+ModuleConfig.mode(module)),b->{ModuleConfig.modeNext(module);clearAndInit();}).dimensions(x,y+90,230,22).build());
 addDrawableChild(ButtonWidget.builder(Text.literal("Back"),b->client.setScreen(parent)).dimensions(x,y+125,230,20).build());}
 @Override public void renderBackground(DrawContext c,int mx,int my,float d){}
 @Override public void render(DrawContext c,int mx,int my,float d){c.fill(0,0,width,height,0x77000000);int x=width/2-125,y=height/2-100;c.fill(x,y,x+250,y+200,0xB8000000);c.drawCenteredTextWithShadow(textRenderer,module+" settings",width/2,y+12,0xFFFFFFFF);super.render(c,mx,my,d);}
 @Override public boolean shouldPause(){return false;}
}