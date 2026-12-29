package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class yxb extends dxb {
    public static final int constructor = 640893467;

    @Override
    public String getName() {
        return "chatFull";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_set_username = TLObject.hasFlag(readInt32, 128);
        this.has_scheduled = TLObject.hasFlag(this.flags, 256);
        this.translations_disabled = TLObject.hasFlag(this.flags, 524288);
        this.has_welcome_messages = TLObject.hasFlag(this.flags, 2097152);
        this.id = inputSerializedData.readInt64(z);
        this.about = inputSerializedData.readString(z);
        this.participants = tyb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.notify_settings = zkc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.exported_invite = o2c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info = Vector.deserialize(inputSerializedData, new nfe((byte) 2), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.call = y6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.groupcall_default_join_as = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.theme_emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.requests_pending = inputSerializedData.readInt32(z);
            this.recent_requesters = Vector.deserializeLong(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.available_reactions = yyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.reactions_limit = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(640893467);
        int flag = TLObject.setFlag(this.flags, 128, this.can_set_username);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 256, this.has_scheduled);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 524288, this.translations_disabled);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2097152, this.has_welcome_messages);
        this.flags = flag4;
        if (this.theme_emoticon != null) {
            z = true;
        } else {
            z = false;
        }
        int flag5 = TLObject.setFlag(flag4, 65536, z);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.about);
        this.participants.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.chat_photo.serializeToStream(outputSerializedData);
        }
        this.notify_settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.exported_invite.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.bot_info);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.call.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16384)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.groupcall_default_join_as.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.theme_emoticon);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            outputSerializedData.writeInt32(this.requests_pending);
            Vector.serializeLong(outputSerializedData, this.recent_requesters);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.available_reactions.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1048576)) {
            outputSerializedData.writeInt32(this.reactions_limit);
        }
    }
}
