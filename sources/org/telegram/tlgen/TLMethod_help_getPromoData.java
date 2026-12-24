package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getPromoData extends TLMethod<TLRPC.help_PromoData> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1063816159);
    }

    @Override
    public TLRPC.help_PromoData deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_PromoData.TLdeserialize(inputSerializedData, i, z);
    }
}
