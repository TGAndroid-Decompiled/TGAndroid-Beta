package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_tonConnectGetSessions extends TLMethod<TL_wallet.tonConnectSessions> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1476414098);
    }

    @Override
    public TL_wallet.tonConnectSessions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.tonConnectSessions.TLdeserialize(inputSerializedData, i, z);
    }
}
