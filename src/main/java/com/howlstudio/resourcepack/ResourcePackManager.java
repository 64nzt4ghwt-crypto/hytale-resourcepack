package com.howlstudio.resourcepack;
import com.hypixel.hytale.component.Ref; import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import java.nio.file.*; import java.util.*;
public class ResourcePackManager {
    private final Path dataDir;
    private String url="", hash="", description="Server Resource Pack";
    private boolean required=false;
    private final Set<UUID> accepted=new HashSet<>();
    private final Set<UUID> declined=new HashSet<>();
    public ResourcePackManager(Path d){this.dataDir=d;try{Files.createDirectories(d);}catch(Exception e){}load();}
    public String getUrl(){return url;}
    public boolean isRequired(){return required;}
    public void trackAccept(UUID uid){accepted.add(uid);declined.remove(uid);}
    public void trackDecline(UUID uid){declined.add(uid);accepted.remove(uid);}
    public void save(){try{String cfg="url="+url+"\nhash="+hash+"\ndescription="+description+"\nrequired="+required;Files.writeString(dataDir.resolve("config.txt"),cfg);}catch(Exception e){}}
    private void load(){try{Path f=dataDir.resolve("config.txt");if(!Files.exists(f))return;for(String l:Files.readAllLines(f)){String[]p=l.split("=",2);if(p.length<2)continue;switch(p[0]){case"url"->url=p[1];case"hash"->hash=p[1];case"description"->description=p[1];case"required"->required=Boolean.parseBoolean(p[1]);};}}catch(Exception e){}}
    public AbstractPlayerCommand getRPCommand(){
        return new AbstractPlayerCommand("resourcepack","[Admin] Manage resource pack. /rp status|set <url>|required|stats"){
            @Override protected void execute(CommandContext ctx,Store<EntityStore> store,Ref<EntityStore> ref,PlayerRef playerRef,World world){
                String[]args=ctx.getInputString().trim().split("\\s+",2);
                String sub=args.length>0?args[0].toLowerCase():"status";
                switch(sub){
                    case"status"->playerRef.sendMessage(Message.raw("[RP] URL: "+(url.isEmpty()?"(not set)":url)+" | Required: "+required+" | Accepted: "+accepted.size()+" Declined: "+declined.size()));
                    case"set"->{if(args.length<2)break;url=args[1];save();playerRef.sendMessage(Message.raw("[RP] URL set. Players will be prompted on join."));}
                    case"required"->{required=!required;save();playerRef.sendMessage(Message.raw("[RP] Required: "+required));}
                    case"stats"->playerRef.sendMessage(Message.raw("[RP] Accepted: "+accepted.size()+" | Declined: "+declined.size()+" | Total tracked: "+(accepted.size()+declined.size())));
                    default->playerRef.sendMessage(Message.raw("Usage: /resourcepack status|set <url>|required|stats"));
                }
            }
        };
    }
}
