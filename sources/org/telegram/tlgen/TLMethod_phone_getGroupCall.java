package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public class TLMethod_phone_getGroupCall extends TLMethod<TL_phone.groupCall> {
    public TLRPC.InputGroupCall call;
    public int limit;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(68699611);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_phone.groupCall deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.groupCall.TLdeserialize(inputSerializedData, i, z);
    }
}
