package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getPremiumPromo extends TLMethod<TLRPC.TL_help_premiumPromo> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1206152236);
    }

    @Override
    public TLRPC.TL_help_premiumPromo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_help_premiumPromo.TLdeserialize(inputSerializedData, i, z);
    }
}
