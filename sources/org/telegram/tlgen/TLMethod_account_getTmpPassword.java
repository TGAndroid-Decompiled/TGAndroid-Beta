package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getTmpPassword extends TLMethod<TL_account.tmpPassword> {
    public TLRPC.InputCheckPasswordSRP password;
    public int period;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1151208273);
        this.password.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.period);
    }

    @Override
    public TL_account.tmpPassword deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.tmpPassword.TLdeserialize(inputSerializedData, i, z);
    }
}
