package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_tonConnectRegisterKey extends TLMethod<TL_wallet.tonConnectChallenge> {
    public String client_id;
    public long session_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(864800540);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeString(this.client_id);
    }

    @Override
    public TL_wallet.tonConnectChallenge deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.tonConnectChallenge.TLdeserialize(inputSerializedData, i, z);
    }
}
