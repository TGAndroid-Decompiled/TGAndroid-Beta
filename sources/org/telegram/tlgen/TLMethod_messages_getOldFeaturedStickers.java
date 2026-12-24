package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getOldFeaturedStickers extends TLMethod<TLRPC.messages_FeaturedStickers> {
    public long hash;
    public int limit;
    public int offset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2127598753);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_FeaturedStickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_FeaturedStickers.TLdeserialize(inputSerializedData, i, z);
    }
}
