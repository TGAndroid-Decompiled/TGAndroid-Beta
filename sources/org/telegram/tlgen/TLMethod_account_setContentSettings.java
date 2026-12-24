package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_account_setContentSettings extends TLMethod<TLRPC.Bool> {
    private int flags;
    public boolean sensitive_enabled;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1250643605);
        int flag = TLObject.setFlag(this.flags, 1, this.sensitive_enabled);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
