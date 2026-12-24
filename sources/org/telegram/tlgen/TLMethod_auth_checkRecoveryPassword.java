package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_auth_checkRecoveryPassword extends TLMethod<TLRPC.Bool> {
    public String code;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(221691769);
        outputSerializedData.writeString(this.code);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
