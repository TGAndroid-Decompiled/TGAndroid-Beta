package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class xlc extends wlc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-5);
        this.flags = readInt32;
        this.autoplay = TLObject.hasFlag(readInt32, 1);
        this.loop = TLObject.hasFlag(this.flags, 2);
        this.video_id = inputSerializedData.readInt64(z);
        this.caption = qbi.a(urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z));
    }
}
