package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_requestSimBindNative extends TLMethod<TL_account.simBindNonce> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1351613444);
    }

    @Override
    public TL_account.simBindNonce deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.simBindNonce.TLdeserialize(inputSerializedData, i, z);
    }
}
