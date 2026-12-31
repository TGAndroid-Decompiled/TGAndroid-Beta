package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class zlb extends rlb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 7;
        this.user_id = inputSerializedData.readInt32(z);
        inputSerializedData.readInt32(z);
        inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        this.commands = Vector.deserialize(inputSerializedData, new nkb((byte) 2), z);
    }
}
