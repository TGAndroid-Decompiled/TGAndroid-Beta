package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getMaskStickers extends TLMethod<TLRPC.messages_AllStickers> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1678738104);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_AllStickers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_AllStickers.TLdeserialize(inputSerializedData, i, z);
    }
}
