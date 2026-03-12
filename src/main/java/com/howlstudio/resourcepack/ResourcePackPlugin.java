package com.howlstudio.resourcepack;
import com.hypixel.hytale.server.core.command.system.CommandManager;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
/** ResourcePack — Manage and prompt server resource pack. Auto-send on join, track acceptance status. */
public final class ResourcePackPlugin extends JavaPlugin {
    private ResourcePackManager mgr;
    public ResourcePackPlugin(JavaPluginInit init){super(init);}
    @Override protected void setup(){
        System.out.println("[ResourcePack] Loading...");
        mgr=new ResourcePackManager(getDataDirectory());
        new ResourcePackListener(mgr).register();
        CommandManager.get().register(mgr.getRPCommand());
        System.out.println("[ResourcePack] Ready. URL: "+(mgr.getUrl().isEmpty()?"(not set)":mgr.getUrl()));
    }
    @Override protected void shutdown(){if(mgr!=null)mgr.save();System.out.println("[ResourcePack] Stopped.");}
}
