package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_auth_logOut extends TLMethod<TLRPC.TL_auth_loggedOut> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1047706137);
    }

    @Override
    public TLRPC.TL_auth_loggedOut deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_auth_loggedOut.TLdeserialize(inputSerializedData, i, z);
    }
}
