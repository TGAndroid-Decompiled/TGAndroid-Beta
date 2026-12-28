package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ytc extends zsc {
    public long chat_id;
    public boolean is_admin;
    public long user_id;
    public int version;

    @Override
    public final String getName() {
        return "updateChatParticipantAdmin";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        this.is_admin = inputSerializedData.readBool(z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-674602590);
        outputSerializedData.writeInt64(this.chat_id);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeBool(this.is_admin);
        outputSerializedData.writeInt32(this.version);
    }
}
