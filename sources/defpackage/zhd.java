package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class zhd extends yhd {
    @Override
    public final String getName() {
        return "contacts.blocked";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.blocked = Vector.deserialize(inputSerializedData, new ddd((byte) 24), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(182326673);
        Vector.serialize(outputSerializedData, this.blocked);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
