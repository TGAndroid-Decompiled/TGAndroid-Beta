package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class xwb extends tub {
    public static final int constructor = 2060538432;
    public int subscription_until_date;

    @Override
    public String getName() {
        return "channel";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creator = TLObject.hasFlag(readInt32, 1);
        this.left = TLObject.hasFlag(this.flags, 4);
        this.broadcast = TLObject.hasFlag(this.flags, 32);
        this.verified = TLObject.hasFlag(this.flags, 128);
        this.megagroup = TLObject.hasFlag(this.flags, 256);
        this.restricted = TLObject.hasFlag(this.flags, 512);
        this.signatures = TLObject.hasFlag(this.flags, 2048);
        this.min = TLObject.hasFlag(this.flags, 4096);
        this.scam = TLObject.hasFlag(this.flags, 524288);
        this.has_link = TLObject.hasFlag(this.flags, 1048576);
        this.has_geo = TLObject.hasFlag(this.flags, 2097152);
        this.slowmode_enabled = TLObject.hasFlag(this.flags, 4194304);
        this.call_active = TLObject.hasFlag(this.flags, 8388608);
        this.call_not_empty = TLObject.hasFlag(this.flags, 16777216);
        this.fake = TLObject.hasFlag(this.flags, 33554432);
        this.gigagroup = TLObject.hasFlag(this.flags, 67108864);
        this.noforwards = TLObject.hasFlag(this.flags, 134217728);
        this.join_to_send = TLObject.hasFlag(this.flags, 268435456);
        this.join_request = TLObject.hasFlag(this.flags, 536870912);
        this.forum = TLObject.hasFlag(this.flags, 1073741824);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.stories_hidden = TLObject.hasFlag(readInt322, 2);
        this.stories_hidden_min = TLObject.hasFlag(this.flags2, 4);
        this.stories_unavailable = TLObject.hasFlag(this.flags2, 8);
        this.signature_profiles = TLObject.hasFlag(this.flags2, 4096);
        this.autotranslation = TLObject.hasFlag(this.flags2, 32768);
        this.broadcast_messages_allowed = TLObject.hasFlag(this.flags2, 65536);
        this.monoforum = TLObject.hasFlag(this.flags2, 131072);
        this.forum_tabs = TLObject.hasFlag(this.flags2, 524288);
        this.in_news = TLObject.hasFlag(this.flags2, 2097152);
        this.forum_sidebar = TLObject.hasFlag(this.flags2, 8388608);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 64)) {
            this.username = inputSerializedData.readString(z);
        }
        this.photo = TLRPC.ChatPhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 512)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new wbe((byte) 4), z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.admin_rights = TLRPC.TL_chatAdminRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.participants_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.usernames = Vector.deserialize(inputSerializedData, new wbe((byte) 5), z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories_max_id = llc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.profile_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.emoji_status = TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            this.level = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.subscription_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 8192)) {
            this.bot_verification_icon = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 16384)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.linked_monoforum_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 1048576)) {
            this.linked_community_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 4194304)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2060538432);
        int flag = TLObject.setFlag(this.flags, 1, this.creator);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.left);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.broadcast);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.verified);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.megagroup);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 512, this.restricted);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 2048, this.signatures);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 4096, this.min);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 524288, this.scam);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 1048576, this.has_link);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 2097152, this.has_geo);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 4194304, this.slowmode_enabled);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 8388608, this.call_active);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 16777216, this.call_not_empty);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 33554432, this.fake);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 67108864, this.gigagroup);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, 134217728, this.noforwards);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, 268435456, this.join_to_send);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, 536870912, this.join_request);
        this.flags = flag19;
        int flag20 = TLObject.setFlag(flag19, 1073741824, this.forum);
        this.flags = flag20;
        outputSerializedData.writeInt32(flag20);
        int flag21 = TLObject.setFlag(this.flags2, 2, this.stories_hidden);
        this.flags2 = flag21;
        int flag22 = TLObject.setFlag(flag21, 4, this.stories_hidden_min);
        this.flags2 = flag22;
        int flag23 = TLObject.setFlag(flag22, 8, this.stories_unavailable);
        this.flags2 = flag23;
        int flag24 = TLObject.setFlag(flag23, 4096, this.signature_profiles);
        this.flags2 = flag24;
        int flag25 = TLObject.setFlag(flag24, 32768, this.autotranslation);
        this.flags2 = flag25;
        int flag26 = TLObject.setFlag(flag25, 65536, this.broadcast_messages_allowed);
        this.flags2 = flag26;
        int flag27 = TLObject.setFlag(flag26, 131072, this.monoforum);
        this.flags2 = flag27;
        int flag28 = TLObject.setFlag(flag27, 524288, this.forum_tabs);
        this.flags2 = flag28;
        int flag29 = TLObject.setFlag(flag28, 2097152, this.in_news);
        this.flags2 = flag29;
        int flag30 = TLObject.setFlag(flag29, 8388608, this.forum_sidebar);
        this.flags2 = flag30;
        outputSerializedData.writeInt32(flag30);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 8192)) {
            outputSerializedData.writeInt64(this.access_hash);
        }
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.username);
        }
        this.photo.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 512)) {
            Vector.serialize(outputSerializedData, this.restriction_reason);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.banned_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.default_banned_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.participants_count);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            Vector.serialize(outputSerializedData, this.usernames);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.stories_max_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 128)) {
            this.color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.profile_color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.emoji_status.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1024)) {
            outputSerializedData.writeInt32(this.level);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            outputSerializedData.writeInt32(this.subscription_until_date);
        }
        if (TLObject.hasFlag(this.flags2, 8192)) {
            outputSerializedData.writeInt64(this.bot_verification_icon);
        }
        if (TLObject.hasFlag(this.flags2, 16384)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            outputSerializedData.writeInt64(this.linked_monoforum_id);
        }
        if (TLObject.hasFlag(this.flags2, 1048576)) {
            outputSerializedData.writeInt64(this.linked_community_id);
        }
        if (TLObject.hasFlag(this.flags2, 4194304)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
    }
}
