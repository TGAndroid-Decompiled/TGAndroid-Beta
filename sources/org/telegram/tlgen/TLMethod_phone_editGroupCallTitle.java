package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_phone_editGroupCallTitle extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputGroupCall call;
    public String title;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(480685066);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
