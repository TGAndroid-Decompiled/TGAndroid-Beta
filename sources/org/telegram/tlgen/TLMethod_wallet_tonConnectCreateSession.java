package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_tonConnectCreateSession extends TLMethod<TL_wallet.tonConnectSession> {
    public String dapp_client_id;
    public String manifest_url;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-862777274);
        outputSerializedData.writeString(this.dapp_client_id);
        outputSerializedData.writeString(this.manifest_url);
    }

    @Override
    public TL_wallet.tonConnectSession deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
    }
}
