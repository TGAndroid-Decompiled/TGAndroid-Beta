package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_sendVerifyEmailCode extends TLMethod<TL_account.sentEmailCode> {
    public String email;
    public TLRPC.EmailVerifyPurpose purpose;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1730136133);
        this.purpose.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.email);
    }

    @Override
    public TL_account.sentEmailCode deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.sentEmailCode.TLdeserialize(inputSerializedData, i, z);
    }
}
