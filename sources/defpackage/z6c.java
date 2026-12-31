package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class z6c extends q6c {
    @Override
    public final String getName() {
        return "inputStickerSetEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-4838507);
    }
}
