package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getMyStickers extends TLMethod<TLRPC.TL_messages_myStickers> {
    public int limit;
    public long offset_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-793386500);
        outputSerializedData.writeInt64(this.offset_id);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TLRPC.TL_messages_myStickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_myStickers.TLdeserialize(inputSerializedData, i, z);
    }
}
