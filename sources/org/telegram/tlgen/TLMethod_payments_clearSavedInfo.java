package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_clearSavedInfo extends TLMethod<TLRPC.Bool> {
    public boolean credentials;
    private int flags;
    public boolean info;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-667062079);
        int flag = TLObject.setFlag(this.flags, 1, this.credentials);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.info);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
