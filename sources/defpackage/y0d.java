package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class y0d extends qzc {
    public static final int constructor = -1313289085;
    public boolean attach_menu_enabled;
    public boolean bot_guestchat;
    public String lang_code;
    public boolean restricted;

    @Override
    public String getName() {
        return "user";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.self = TLObject.hasFlag(readInt32, 1024);
        this.contact = TLObject.hasFlag(this.flags, 2048);
        this.mutual_contact = TLObject.hasFlag(this.flags, 4096);
        this.deleted = TLObject.hasFlag(this.flags, 8192);
        this.bot = TLObject.hasFlag(this.flags, 16384);
        this.bot_chat_history = TLObject.hasFlag(this.flags, 32768);
        this.bot_nochats = TLObject.hasFlag(this.flags, 65536);
        this.verified = TLObject.hasFlag(this.flags, 131072);
        this.restricted = TLObject.hasFlag(this.flags, 262144);
        this.min = TLObject.hasFlag(this.flags, 1048576);
        this.bot_inline_geo = TLObject.hasFlag(this.flags, 2097152);
        this.support = TLObject.hasFlag(this.flags, 8388608);
        this.scam = TLObject.hasFlag(this.flags, 16777216);
        this.apply_min_photo = TLObject.hasFlag(this.flags, 33554432);
        this.fake = TLObject.hasFlag(this.flags, 67108864);
        this.bot_attach_menu = TLObject.hasFlag(this.flags, 134217728);
        this.premium = TLObject.hasFlag(this.flags, 268435456);
        this.attach_menu_enabled = TLObject.hasFlag(this.flags, 536870912);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.bot_can_edit = TLObject.hasFlag(readInt322, 2);
        this.close_friend = TLObject.hasFlag(this.flags2, 4);
        this.stories_hidden = TLObject.hasFlag(this.flags2, 8);
        this.stories_unavailable = TLObject.hasFlag(this.flags2, 16);
        this.contact_require_premium = TLObject.hasFlag(this.flags2, 1024);
        this.bot_business = TLObject.hasFlag(this.flags2, 2048);
        this.bot_has_main_app = TLObject.hasFlag(this.flags2, 8192);
        this.bot_forum_view = TLObject.hasFlag(this.flags2, 65536);
        this.bot_forum_can_manage_topics = TLObject.hasFlag(this.flags2, 131072);
        this.bot_can_manage_bots = TLObject.hasFlag(this.flags2, 262144);
        this.bot_guestchat = TLObject.hasFlag(this.flags2, 524288);
        this.bot_guard = TLObject.hasFlag(this.flags2, 1048576);
        this.bot_forum_sidebar = TLObject.hasFlag(this.flags2, 4194304);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.first_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.last_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.username = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.phone = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo = TLRPC.UserProfilePhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.status = n0d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.bot_info_version = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.restriction_reason = Vector.deserialize(inputSerializedData, new wbe((byte) 4), z);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            this.bot_inline_placeholder = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            this.lang_code = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            this.emoji_status = TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.usernames = Vector.deserialize(inputSerializedData, new wbe((byte) 5), z);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.stories_max_id = llc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.profile_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 4096)) {
            this.bot_active_users = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 16384)) {
            this.bot_verification_icon = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 2097152)) {
            this.linked_community_id = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        outputSerializedData.writeInt32(-1313289085);
        int flag = TLObject.setFlag(this.flags, 1024, this.self);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2048, this.contact);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4096, this.mutual_contact);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8192, this.deleted);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16384, this.bot);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32768, this.bot_chat_history);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 65536, this.bot_nochats);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 131072, this.verified);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 262144, this.restricted);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 1048576, this.min);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 2097152, this.bot_inline_geo);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 8388608, this.support);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 16777216, this.scam);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 33554432, this.apply_min_photo);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 67108864, this.fake);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 134217728, this.bot_attach_menu);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, 268435456, this.premium);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, 536870912, this.attach_menu_enabled);
        this.flags = flag18;
        if (this.username != null) {
            z = true;
        } else {
            z = false;
        }
        int flag19 = TLObject.setFlag(flag18, 8, z);
        this.flags = flag19;
        if (this.bot_inline_placeholder != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag20 = TLObject.setFlag(flag19, 524288, z2);
        this.flags = flag20;
        if (this.lang_code != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag21 = TLObject.setFlag(flag20, 4194304, z3);
        this.flags = flag21;
        outputSerializedData.writeInt32(flag21);
        int flag22 = TLObject.setFlag(this.flags2, 2, this.bot_can_edit);
        this.flags2 = flag22;
        int flag23 = TLObject.setFlag(flag22, 4, this.close_friend);
        this.flags2 = flag23;
        int flag24 = TLObject.setFlag(flag23, 8, this.stories_hidden);
        this.flags2 = flag24;
        int flag25 = TLObject.setFlag(flag24, 16, this.stories_unavailable);
        this.flags2 = flag25;
        int flag26 = TLObject.setFlag(flag25, 1024, this.contact_require_premium);
        this.flags2 = flag26;
        int flag27 = TLObject.setFlag(flag26, 2048, this.bot_business);
        this.flags2 = flag27;
        int flag28 = TLObject.setFlag(flag27, 8192, this.bot_has_main_app);
        this.flags2 = flag28;
        int flag29 = TLObject.setFlag(flag28, 65536, this.bot_forum_view);
        this.flags2 = flag29;
        int flag30 = TLObject.setFlag(flag29, 131072, this.bot_forum_can_manage_topics);
        this.flags2 = flag30;
        int flag31 = TLObject.setFlag(flag30, 262144, this.bot_can_manage_bots);
        this.flags2 = flag31;
        int flag32 = TLObject.setFlag(flag31, 524288, this.bot_guestchat);
        this.flags2 = flag32;
        int flag33 = TLObject.setFlag(flag32, 1048576, this.bot_guard);
        this.flags2 = flag33;
        int flag34 = TLObject.setFlag(flag33, 4194304, this.bot_forum_sidebar);
        this.flags2 = flag34;
        if (this.color != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag35 = TLObject.setFlag(flag34, 256, z4);
        this.flags2 = flag35;
        if (this.profile_color != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag36 = TLObject.setFlag(flag35, 512, z5);
        this.flags2 = flag36;
        outputSerializedData.writeInt32(flag36);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.access_hash);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.first_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.last_name);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.username);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.phone);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.status.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            outputSerializedData.writeInt32(this.bot_info_version);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            Vector.serialize(outputSerializedData, this.restriction_reason);
        }
        if (TLObject.hasFlag(this.flags, 524288)) {
            outputSerializedData.writeString(this.bot_inline_placeholder);
        }
        if (TLObject.hasFlag(this.flags, 4194304)) {
            outputSerializedData.writeString(this.lang_code);
        }
        if (TLObject.hasFlag(this.flags, 1073741824)) {
            this.emoji_status.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            Vector.serialize(outputSerializedData, this.usernames);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.stories_max_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 512)) {
            this.profile_color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 4096)) {
            outputSerializedData.writeInt32(this.bot_active_users);
        }
        if (TLObject.hasFlag(this.flags2, 16384)) {
            outputSerializedData.writeInt64(this.bot_verification_icon);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, 2097152)) {
            outputSerializedData.writeInt64(this.linked_community_id);
        }
    }
}
