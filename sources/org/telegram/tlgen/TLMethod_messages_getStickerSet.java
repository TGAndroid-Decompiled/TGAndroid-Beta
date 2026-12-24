package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getStickerSet extends TLMethod<TLRPC.TL_messages_stickerSet> {
    public int hash;
    public TLRPC.InputStickerSet stickerset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-928977804);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.TL_messages_stickerSet deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSet.TLdeserialize(inputSerializedData, i, z);
    }
}
