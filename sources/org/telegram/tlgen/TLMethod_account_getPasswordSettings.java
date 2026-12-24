package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getPasswordSettings extends TLMethod<TL_account.passwordSettings> {
    public TLRPC.InputCheckPasswordSRP password;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1663767815);
        this.password.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_account.passwordSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.passwordSettings.TLdeserialize(inputSerializedData, i, z);
    }
}
