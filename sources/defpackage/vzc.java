package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
public final class vzc extends uzc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.packs = Vector.deserialize(inputSerializedData, new zgc((byte) 16), z);
        this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }
}
