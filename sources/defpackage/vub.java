package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class vub extends TLObject {
    public String about;
    public int admins_count;
    public boolean antispam;
    public int available_min_id;
    public int banned_count;
    public boolean blocked;
    public int boosts_applied;
    public int boosts_unrestrict;
    public orb bot_verification;
    public h4c call;
    public boolean can_delete_channel;
    public boolean can_set_location;
    public boolean can_set_stickers;
    public boolean can_set_username;
    public boolean can_view_participants;
    public boolean can_view_revenue;
    public boolean can_view_stars_revenue;
    public boolean can_view_stats;
    public TLRPC.Photo chat_photo;
    public cic default_send_as;
    public TLRPC.StickerSet emojiset;
    public xzb exported_invite;
    public int flags;
    public int flags2;
    public int folder_id;
    public cic groupcall_default_join_as;
    public long guard_bot_id;
    public boolean has_scheduled;
    public boolean has_welcome_messages;
    public boolean hidden_prehistory;
    public long id;
    public long inviterId;
    public int invitesCount;
    public int kicked_count;
    public long linked_chat_id;
    public iub location;
    public xkc main_tab;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public hic notify_settings;
    public int online_count;
    public boolean paid_media_allowed;
    public boolean paid_messages_available;
    public boolean paid_reactions_available;
    public lwb participants;
    public int participants_count;
    public boolean participants_hidden;
    public int pinned_msg_id;
    public int pts;
    public int reactions_limit;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int requests_pending;
    public boolean restricted_sponsored;
    public long send_paid_messages_stars;
    public poc share_theme;
    public int slowmode_next_send_date;
    public int slowmode_seconds;
    public boolean stargifts_available;
    public int stargifts_count;
    public int stats_dc;
    public TLRPC.StickerSet stickerset;
    public nic stories;
    public boolean stories_pinned_available;
    public String theme_emoticon;
    public boolean translations_disabled;
    public int ttl_period;
    public int unread_count;
    public boolean view_forum_as_messages;
    public s1d wallpaper;
    public ArrayList<oqb> bot_info = new ArrayList<>();
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public qwb available_reactions = new TLObject();
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<mxb> linked_peers = new ArrayList<>();

    public static vub TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vubVar;
        switch (i) {
            case -1977734781:
                vubVar = new vub();
                break;
            case -1781833897:
                vubVar = new TLRPC.TL_channelFull_layer70();
                break;
            case -1749097118:
                vubVar = new TLRPC.TL_channelFull_layer52();
                break;
            case -1736252138:
                vubVar = new TLRPC.TL_channelFull_layer101();
                break;
            case -1640751649:
                vubVar = new TLRPC.TL_channelFull_layer48();
                break;
            case -1611417512:
                vubVar = new vub();
                break;
            case -1605464774:
                vubVar = new vub();
                break;
            case -1146407795:
                vubVar = new vub();
                break;
            case -1009430225:
                vubVar = new TLRPC.TL_channelFull_layer67();
                break;
            case -993731264:
                vubVar = new vub();
                break;
            case -908914376:
                vubVar = new vub();
                break;
            case -877254512:
                vubVar = new TLRPC.TL_channelFull_layer89();
                break;
            case -877157113:
                vubVar = new vub();
                break;
            case -779165146:
                vubVar = new TLRPC.TL_chatFull_layer144();
                break;
            case -529258018:
                vubVar = new vub();
                break;
            case -516145888:
                vubVar = new TLRPC.TL_channelFull_layer139();
                break;
            case -455036259:
                vubVar = new vub();
                break;
            case -374179305:
                vubVar = new vub();
                break;
            case -362240487:
                vubVar = new TLRPC.TL_channelFull_layer144();
                break;
            case -304961647:
                vubVar = new TLRPC.TL_chatFull_layer92();
                break;
            case -281384243:
                vubVar = new vub();
                break;
            case -261341160:
                vubVar = new vub();
                break;
            case -253335766:
                vubVar = new vub();
                break;
            case -231385849:
                vubVar = new vub();
                break;
            case -213431562:
                vubVar = new vub();
                break;
            case -88925533:
                vubVar = new TLRPC.TL_channelFull_old();
                break;
            case 56920439:
                vubVar = new TLRPC.TL_channelFull_layer99();
                break;
            case 231260545:
                vubVar = new vub();
                break;
            case 254528367:
                vubVar = new vub();
                break;
            case 277964371:
                vubVar = new TLRPC.TL_channelFull_layer103();
                break;
            case 401891279:
                vubVar = new TLRPC.TL_channelFull_layer71();
                break;
            case 461151667:
                vubVar = new vub();
                break;
            case 478652186:
                vubVar = new TLRPC.TL_channelFull_layer98();
                break;
            case 581055962:
                vubVar = new vub();
                break;
            case 625524791:
                vubVar = new vub();
                break;
            case 640893467:
                vubVar = new vub();
                break;
            case 763976820:
                vubVar = new TLRPC.TL_channelFull_layer110();
                break;
            case 771925524:
                vubVar = new TLRPC.TL_chatFull_layer87();
                break;
            case 793980732:
                vubVar = new vub();
                break;
            case 1153455271:
                vubVar = new vub();
                break;
            case 1185349556:
                vubVar = new vub();
                break;
            case 1235264985:
                vubVar = new vub();
                break;
            case 1304281241:
                vubVar = new vub();
                break;
            case 1389789291:
                vubVar = new vub();
                break;
            case 1418477459:
                vubVar = new vub();
                break;
            case 1449537070:
                vubVar = new vub();
                break;
            case 1506802019:
                vubVar = new vub();
                break;
            case 1745581884:
                vubVar = new TLRPC.TL_channelFull_layer176();
                break;
            case 1885799163:
                vubVar = new vub();
                break;
            case 1915758525:
                vubVar = new vub();
                break;
            case 1991201921:
                vubVar = new TLRPC.TL_channelFull_layer72();
                break;
            case 2055070967:
                vubVar = new vub();
                break;
            default:
                vubVar = null;
                break;
        }
        return (vub) TLObject.TLdeserialize("ChatFull", vubVar, inputSerializedData, i, z);
    }
}
