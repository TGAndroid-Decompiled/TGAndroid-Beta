package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xfc extends wfc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.comments = TLObject.hasFlag(readInt32, 1);
        this.replies = inputSerializedData.readInt32(z);
        this.replies_pts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.recent_repliers = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.channel_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.read_max_id = inputSerializedData.readInt32(z);
        }
    }
}
