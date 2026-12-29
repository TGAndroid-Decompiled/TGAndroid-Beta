package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class xac extends oac {
    @Override
    public final String getName() {
        return "inputStickerSetPremiumGifts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-930399486);
    }
}
