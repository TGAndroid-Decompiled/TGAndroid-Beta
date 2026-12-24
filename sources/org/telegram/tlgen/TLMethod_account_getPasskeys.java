package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getPasskeys extends TLMethod<TL_account.Passkeys> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-367063982);
    }

    @Override
    public TL_account.Passkeys deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.Passkeys.TLdeserialize(inputSerializedData, i, z);
    }
}
