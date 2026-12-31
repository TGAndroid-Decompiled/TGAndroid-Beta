package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class w0d extends t0d {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-25);
        this.flags = readInt32;
        this.blocked = TLObject.hasFlag(readInt32, 1);
        this.blocked_my_stories_from = TLObject.hasFlag(this.flags, 2);
        this.user_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reaction = qqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
