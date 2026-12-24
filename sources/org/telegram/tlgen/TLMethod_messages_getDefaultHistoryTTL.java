package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getDefaultHistoryTTL extends TLMethod<TLRPC.TL_defaultHistoryTTL> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1703637384);
    }

    @Override
    public TLRPC.TL_defaultHistoryTTL deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_defaultHistoryTTL.TLdeserialize(inputSerializedData, i, z);
    }
}
