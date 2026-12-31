package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class wld extends vld {
    @Override
    public final String getName() {
        return "messages.chats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1694474197);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
