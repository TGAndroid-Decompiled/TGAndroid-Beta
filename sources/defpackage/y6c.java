package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class y6c extends q6c {
    @Override
    public final String getName() {
        return "inputStickerSetEmojiGenericAnimations";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(80008398);
    }
}
