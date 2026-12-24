package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_auth_requestPasswordRecovery extends TLMethod<TLRPC.TL_auth_passwordRecovery> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-661144474);
    }

    @Override
    public TLRPC.TL_auth_passwordRecovery deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_auth_passwordRecovery.TLdeserialize(inputSerializedData, i, z);
    }
}
