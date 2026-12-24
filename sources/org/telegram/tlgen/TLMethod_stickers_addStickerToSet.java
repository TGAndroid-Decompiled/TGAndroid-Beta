package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_stickers_addStickerToSet extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public TLRPC.TL_inputStickerSetItem sticker;
    public TLRPC.InputStickerSet stickerset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2041315650);
        this.stickerset.serializeToStream(outputSerializedData);
        this.sticker.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSet.TLdeserialize(inputSerializedData, i, z);
    }
}
