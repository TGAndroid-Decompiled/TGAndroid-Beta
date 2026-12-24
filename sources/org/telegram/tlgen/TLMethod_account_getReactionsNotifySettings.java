package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getReactionsNotifySettings extends TLMethod<TL_account.TL_reactionsNotifySettings> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(115172684);
    }

    @Override
    public TL_account.TL_reactionsNotifySettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.TL_reactionsNotifySettings.TLdeserialize(inputSerializedData, i, z);
    }
}
