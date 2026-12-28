package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class xid extends wid {
    @Override
    public final String getName() {
        return "users.users";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1658259128);
        Vector.serialize(outputSerializedData, this.users);
    }
}
