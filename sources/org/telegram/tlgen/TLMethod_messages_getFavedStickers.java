package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getFavedStickers extends TLMethod<TLRPC.messages_FavedStickers> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(82946729);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_FavedStickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_FavedStickers.TLdeserialize(inputSerializedData, i, z);
    }
}
