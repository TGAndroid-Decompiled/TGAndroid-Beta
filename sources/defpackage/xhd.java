package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xhd extends TLMethod {
    public TLRPC.InputDocument sticker;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSet.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stickers.removeStickerFromSet";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-143257775);
        this.sticker.serializeToStream(outputSerializedData);
    }
}
