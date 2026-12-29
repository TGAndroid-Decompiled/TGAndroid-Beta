package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class zac extends oac {
    @Override
    public final String getName() {
        return "inputStickerSetTonGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(485912992);
    }
}
