package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getWebAuthorizations extends TLMethod<TL_account.webAuthorizations> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(405695855);
    }

    @Override
    public TL_account.webAuthorizations deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.webAuthorizations.TLdeserialize(inputSerializedData, i, z);
    }
}
