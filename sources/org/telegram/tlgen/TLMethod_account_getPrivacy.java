package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getPrivacy extends TLMethod<TL_account.privacyRules> {
    public TLRPC.InputPrivacyKey key;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-623130288);
        this.key.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_account.privacyRules deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.privacyRules.TLdeserialize(inputSerializedData, i, z);
    }
}
