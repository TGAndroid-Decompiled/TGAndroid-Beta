package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class wzc extends szc {
    @Override
    public final String getName() {
        return "stickerSetMultiCovered";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.covers = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(872932635);
        this.set.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.covers);
    }
}
