package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_auth_finishFirebasePnvLogin extends TLMethod<TLRPC.auth_Authorization> {
    public String google_token;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(746916172);
        outputSerializedData.writeString(this.google_token);
    }

    @Override
    public TLRPC.auth_Authorization deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }
}
