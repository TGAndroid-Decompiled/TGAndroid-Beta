package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_tonConnectNextEventId extends TLMethod<TL_wallet.tonConnectNextEventId> {
    public long session_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2002612804);
        outputSerializedData.writeInt64(this.session_id);
    }

    @Override
    public TL_wallet.tonConnectNextEventId deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.tonConnectNextEventId.TLdeserialize(inputSerializedData, i, z);
    }
}
