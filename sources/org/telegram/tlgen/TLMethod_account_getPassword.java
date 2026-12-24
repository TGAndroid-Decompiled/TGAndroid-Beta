package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getPassword extends TLMethod<TL_account.Password> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1418342645);
    }

    @Override
    public TL_account.Password deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.Password.TLdeserialize(inputSerializedData, i, z);
    }
}
