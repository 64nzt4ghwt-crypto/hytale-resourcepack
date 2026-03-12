package com.howlstudio.resourcepack;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
public class ResourcePackListener {
    private final ResourcePackManager mgr;
    public ResourcePackListener(ResourcePackManager m){this.mgr=m;}
    public void register(){
        HytaleServer.get().getEventBus().registerGlobal(PlayerReadyEvent.class,e->{
            Player p=e.getPlayer();if(p==null)return;
            PlayerRef ref=p.getPlayerRef();if(ref==null)return;
            if(!mgr.getUrl().isEmpty()){
                ref.sendMessage(com.hypixel.hytale.server.core.Message.raw("[ResourcePack] Server resource pack available: "+mgr.getUrl()+(mgr.isRequired()?" (§cREQUIRED§r)":"")));
            }
        });
    }
}
