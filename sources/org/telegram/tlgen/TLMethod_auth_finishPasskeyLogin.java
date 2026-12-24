package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_auth_finishPasskeyLogin extends TLMethod<TLRPC.auth_Authorization> {
    public TL_account.inputPasskeyCredentialPublicKey credential;
    public int flags;
    public long from_auth_key_id;
    public int from_dc_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1739084537);
        outputSerializedData.writeInt32(this.flags);
        this.credential.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.from_dc_id);
            outputSerializedData.writeInt64(this.from_auth_key_id);
        }
    }

    @Override
    public TLRPC.auth_Authorization deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }
}
