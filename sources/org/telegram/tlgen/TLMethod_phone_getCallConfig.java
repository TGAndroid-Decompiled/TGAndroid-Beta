package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_phone_getCallConfig extends TLMethod<TLRPC.TL_dataJSON> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1430593449);
    }

    @Override
    public TLRPC.TL_dataJSON deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, i, z);
    }
}
