package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class xbc extends x9c {
    public int chat_id;

    @Override
    public final String getName() {
        return "updateEncryptedChatTyping";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(386986326);
        outputSerializedData.writeInt32(this.chat_id);
    }
}
