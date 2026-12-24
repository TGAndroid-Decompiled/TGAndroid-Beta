package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getConnectedBots extends TLMethod<TL_account.connectedBots> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1319421967);
    }

    @Override
    public TL_account.connectedBots deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.connectedBots.TLdeserialize(inputSerializedData, i, z);
    }
}
