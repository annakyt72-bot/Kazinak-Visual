package ru.kazinakvisual;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;
public final class ModuleConfig {
 private static final Properties P=new Properties();
 private static final Path FILE=Path.of("config","kazinakvisual.properties");
 private ModuleConfig(){}
 public static void load(){try{Files.createDirectories(FILE.getParent());if(Files.exists(FILE))try(InputStream in=Files.newInputStream(FILE)){P.load(in);}}catch(IOException ignored){}}
 private static void save(){try{Files.createDirectories(FILE.getParent());try(OutputStream out=Files.newOutputStream(FILE)){P.store(out,"KazinakVisual");}}catch(IOException ignored){}}
 private static String k(String m,String s){return m+"."+s;}
 public static boolean enabled(String m){return Boolean.parseBoolean(P.getProperty(k(m,"enabled"),"false"));}
 public static void toggle(String m){P.setProperty(k(m,"enabled"),Boolean.toString(!enabled(m)));save();}
 public static int opacity(String m){return Integer.parseInt(P.getProperty(k(m,"opacity"),"75"));}
 public static void opacityNext(String m){P.setProperty(k(m,"opacity"),Integer.toString(opacity(m)>=100?25:opacity(m)+15));save();}
 public static int scale(String m){return Integer.parseInt(P.getProperty(k(m,"scale"),"100"));}
 public static void scaleNext(String m){P.setProperty(k(m,"scale"),Integer.toString(scale(m)>=200?50:scale(m)+25));save();}
 public static String mode(String m){return P.getProperty(k(m,"mode"),"Default");}
 public static void modeNext(String m){String v=mode(m);P.setProperty(k(m,"mode"),v.equals("Default")?"Compact":v.equals("Compact")?"Detailed":"Default");save();}
}