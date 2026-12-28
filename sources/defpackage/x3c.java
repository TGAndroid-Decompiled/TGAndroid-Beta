package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class x3c extends q3c {
    public x7c stickerset;
    public int thumb_version;

    @Override
    public final String getName() {
        return "inputStickerSetThumb";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = x7c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.thumb_version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1652231205);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.thumb_version);
    }
}
