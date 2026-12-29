package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class yuc extends wuc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-33);
        this.flags = readInt32;
        this.has_viewers = TLObject.hasFlag(readInt32, 2);
        this.views_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.forwards_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reactions = Vector.deserialize(inputSerializedData, new nfe((byte) 19), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reactions_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
        }
    }
}
