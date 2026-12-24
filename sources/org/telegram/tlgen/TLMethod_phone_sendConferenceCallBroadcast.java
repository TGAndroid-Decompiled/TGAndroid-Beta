package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_phone_sendConferenceCallBroadcast extends TLMethod<TLRPC.Updates> {
    public byte[] block;
    public TLRPC.InputGroupCall call;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-965732096);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.block);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
