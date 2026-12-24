package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_getStarsRevenueAdsAccountUrl extends TLMethod<TLRPC.TL_payments_starsRevenueAdsAccountUrl> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-774377531);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_payments_starsRevenueAdsAccountUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_payments_starsRevenueAdsAccountUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
