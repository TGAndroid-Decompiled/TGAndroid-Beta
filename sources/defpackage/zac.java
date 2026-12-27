package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class zac extends x9c {
    public TLRPC.ChatParticipants participants;

    @Override
    public final String getName() {
        return "updateChatParticipants";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.participants = TLRPC.ChatParticipants.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(125178264);
        this.participants.serializeToStream(outputSerializedData);
    }
}
