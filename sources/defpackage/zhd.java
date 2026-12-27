package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zhd extends TLMethod {
    public TLRPC.TL_inputStickerSetItem new_sticker;
    public TLRPC.InputDocument sticker;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSet.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickers.replaceSticker";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1184253338);
        this.sticker.serializeToStream(outputSerializedData);
        this.new_sticker.serializeToStream(outputSerializedData);
    }
}
