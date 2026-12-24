package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_verifyEmail extends TLMethod<TL_account.EmailVerified> {
    public TLRPC.EmailVerifyPurpose purpose;
    public TLRPC.EmailVerification verification;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(53322959);
        this.purpose.serializeToStream(outputSerializedData);
        this.verification.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_account.EmailVerified deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.EmailVerified.TLdeserialize(inputSerializedData, i, z);
    }
}
