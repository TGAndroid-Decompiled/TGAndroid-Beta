package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getAuthorizations extends TLMethod<TL_account.authorizations> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-484392616);
    }

    @Override
    public TL_account.authorizations deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.authorizations.TLdeserialize(inputSerializedData, i, z);
    }
}
