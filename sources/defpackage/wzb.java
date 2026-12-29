package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class wzb extends TLObject {
    public static final int a = 0;
    public String autologin_token;
    public String autoupdate_url_prefix;
    public int base_lang_pack_version;
    public boolean blocked_mode;
    public int call_connect_timeout_ms;
    public int call_packet_timeout_ms;
    public int call_receive_timeout_ms;
    public int call_ring_timeout_ms;
    public int caption_length_max;
    public int channels_read_media_period;
    public int chat_size_max;
    public int date;
    public ArrayList<e0c> dc_options;
    public String dc_txt_domain_name;
    public boolean default_p2p_contacts;
    public int edit_time_limit;
    public int expires;
    private int flags;
    public boolean force_try_ipv6;
    public int forwarded_count_max;
    public boolean fpnv_allowed;
    public String gif_search_username;
    public String img_search_username;
    public int lang_pack_version;
    public String me_url_prefix;
    public int megagroup_size_max;
    public int message_length_max;
    public int notify_cloud_delay_ms;
    public int notify_default_delay_ms;
    public int offline_blur_timeout_ms;
    public int offline_idle_timeout_ms;
    public int online_cloud_timeout_ms;
    public int online_update_period_ms;
    public boolean preload_featured_stickers;
    public int push_chat_limit;
    public int push_chat_period_ms;
    public int rating_e_decay;
    public TLRPC.Reaction reactions_default;
    public boolean revoke_pm_inbox;
    public int revoke_pm_time_limit;
    public int revoke_time_limit;
    public String static_maps_provider;
    public int stickers_recent_limit;
    public String suggested_lang_code;
    public boolean test_mode;
    public int this_dc;
    public int tmp_sessions;
    public String venue_search_username;
    public int webfile_dc_id;

    @Override
    public final String getName() {
        return "config";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.default_p2p_contacts = TLObject.hasFlag(readInt32, 8);
        this.preload_featured_stickers = TLObject.hasFlag(this.flags, 16);
        this.revoke_pm_inbox = TLObject.hasFlag(this.flags, 64);
        this.blocked_mode = TLObject.hasFlag(this.flags, 256);
        this.force_try_ipv6 = TLObject.hasFlag(this.flags, 16384);
        this.fpnv_allowed = TLObject.hasFlag(this.flags, 131072);
        this.date = inputSerializedData.readInt32(z);
        this.expires = inputSerializedData.readInt32(z);
        this.test_mode = inputSerializedData.readBool(z);
        this.this_dc = inputSerializedData.readInt32(z);
        this.dc_options = Vector.deserialize(inputSerializedData, new xrb((byte) 5), z);
        this.dc_txt_domain_name = inputSerializedData.readString(z);
        this.chat_size_max = inputSerializedData.readInt32(z);
        this.megagroup_size_max = inputSerializedData.readInt32(z);
        this.forwarded_count_max = inputSerializedData.readInt32(z);
        this.online_update_period_ms = inputSerializedData.readInt32(z);
        this.offline_blur_timeout_ms = inputSerializedData.readInt32(z);
        this.offline_idle_timeout_ms = inputSerializedData.readInt32(z);
        this.online_cloud_timeout_ms = inputSerializedData.readInt32(z);
        this.notify_cloud_delay_ms = inputSerializedData.readInt32(z);
        this.notify_default_delay_ms = inputSerializedData.readInt32(z);
        this.push_chat_period_ms = inputSerializedData.readInt32(z);
        this.push_chat_limit = inputSerializedData.readInt32(z);
        this.edit_time_limit = inputSerializedData.readInt32(z);
        this.revoke_time_limit = inputSerializedData.readInt32(z);
        this.revoke_pm_time_limit = inputSerializedData.readInt32(z);
        this.rating_e_decay = inputSerializedData.readInt32(z);
        this.stickers_recent_limit = inputSerializedData.readInt32(z);
        this.channels_read_media_period = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.tmp_sessions = inputSerializedData.readInt32(z);
        }
        this.call_receive_timeout_ms = inputSerializedData.readInt32(z);
        this.call_ring_timeout_ms = inputSerializedData.readInt32(z);
        this.call_connect_timeout_ms = inputSerializedData.readInt32(z);
        this.call_packet_timeout_ms = inputSerializedData.readInt32(z);
        this.me_url_prefix = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.autoupdate_url_prefix = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.gif_search_username = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.venue_search_username = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.img_search_username = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.static_maps_provider = inputSerializedData.readString(z);
        }
        this.caption_length_max = inputSerializedData.readInt32(z);
        this.message_length_max = inputSerializedData.readInt32(z);
        this.webfile_dc_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.suggested_lang_code = inputSerializedData.readString(z);
            this.lang_pack_version = inputSerializedData.readInt32(z);
            this.base_lang_pack_version = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.reactions_default = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.autologin_token = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-870702050);
        int flag = TLObject.setFlag(this.flags, 8, this.default_p2p_contacts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.preload_featured_stickers);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 64, this.revoke_pm_inbox);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 256, this.blocked_mode);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16384, this.force_try_ipv6);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 131072, this.fpnv_allowed);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.expires);
        outputSerializedData.writeBool(this.test_mode);
        outputSerializedData.writeInt32(this.this_dc);
        Vector.serialize(outputSerializedData, this.dc_options);
        outputSerializedData.writeString(this.dc_txt_domain_name);
        outputSerializedData.writeInt32(this.chat_size_max);
        outputSerializedData.writeInt32(this.megagroup_size_max);
        outputSerializedData.writeInt32(this.forwarded_count_max);
        outputSerializedData.writeInt32(this.online_update_period_ms);
        outputSerializedData.writeInt32(this.offline_blur_timeout_ms);
        outputSerializedData.writeInt32(this.offline_idle_timeout_ms);
        outputSerializedData.writeInt32(this.online_cloud_timeout_ms);
        outputSerializedData.writeInt32(this.notify_cloud_delay_ms);
        outputSerializedData.writeInt32(this.notify_default_delay_ms);
        outputSerializedData.writeInt32(this.push_chat_period_ms);
        outputSerializedData.writeInt32(this.push_chat_limit);
        outputSerializedData.writeInt32(this.edit_time_limit);
        outputSerializedData.writeInt32(this.revoke_time_limit);
        outputSerializedData.writeInt32(this.revoke_pm_time_limit);
        outputSerializedData.writeInt32(this.rating_e_decay);
        outputSerializedData.writeInt32(this.stickers_recent_limit);
        outputSerializedData.writeInt32(this.channels_read_media_period);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.tmp_sessions);
        }
        outputSerializedData.writeInt32(this.call_receive_timeout_ms);
        outputSerializedData.writeInt32(this.call_ring_timeout_ms);
        outputSerializedData.writeInt32(this.call_connect_timeout_ms);
        outputSerializedData.writeInt32(this.call_packet_timeout_ms);
        outputSerializedData.writeString(this.me_url_prefix);
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.autoupdate_url_prefix);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeString(this.gif_search_username);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeString(this.venue_search_username);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.img_search_username);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            outputSerializedData.writeString(this.static_maps_provider);
        }
        outputSerializedData.writeInt32(this.caption_length_max);
        outputSerializedData.writeInt32(this.message_length_max);
        outputSerializedData.writeInt32(this.webfile_dc_id);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.suggested_lang_code);
            outputSerializedData.writeInt32(this.lang_pack_version);
            outputSerializedData.writeInt32(this.base_lang_pack_version);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.reactions_default.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.autologin_token);
        }
    }
}
