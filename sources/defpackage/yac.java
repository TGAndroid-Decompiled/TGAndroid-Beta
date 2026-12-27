package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yac extends x9c {
    public long chat_id;
    public String rank;
    public long user_id;
    public int version;

    @Override
    public final String getName() {
        return "updateChatParticipantRank";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        this.rank = inputSerializedData.readString(z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1115461703);
        outputSerializedData.writeInt64(this.chat_id);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.rank);
        outputSerializedData.writeInt32(this.version);
    }
}
