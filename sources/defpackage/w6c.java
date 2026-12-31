package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class w6c extends q6c {
    @Override
    public final String getName() {
        return "inputStickerSetEmojiDefaultStatuses";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(701560302);
    }
}
