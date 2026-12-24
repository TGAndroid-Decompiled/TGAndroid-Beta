package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getContentSettings extends TLMethod<TL_account.contentSettings> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1952756306);
    }

    @Override
    public TL_account.contentSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.contentSettings.TLdeserialize(inputSerializedData, i, z);
    }
}
