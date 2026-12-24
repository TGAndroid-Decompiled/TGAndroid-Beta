package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getNearestDc extends TLMethod<TLRPC.TL_nearestDc> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(531836966);
    }

    @Override
    public TLRPC.TL_nearestDc deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_nearestDc.TLdeserialize(inputSerializedData, i, z);
    }
}
