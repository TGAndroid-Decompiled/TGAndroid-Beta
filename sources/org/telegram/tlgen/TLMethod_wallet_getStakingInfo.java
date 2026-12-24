package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_getStakingInfo extends TLMethod<TL_wallet.walletStakingInfo> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1487040261);
    }

    @Override
    public TL_wallet.walletStakingInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.walletStakingInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
