package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_auth_acceptLoginToken extends TLMethod<TLRPC.TL_authorization> {
    public byte[] token;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-392909491);
        outputSerializedData.writeByteArray(this.token);
    }

    @Override
    public TLRPC.TL_authorization deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_authorization.TLdeserialize(inputSerializedData, i, z);
    }
}
