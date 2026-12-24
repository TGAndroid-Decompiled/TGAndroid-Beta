package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_registerPasskey extends TLMethod<TL_account.Passkey> {
    public TL_account.inputPasskeyCredentialPublicKey credential;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1437867990);
        this.credential.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_account.Passkey deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.Passkey.TLdeserialize(inputSerializedData, i, z);
    }
}
