package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_payments;
public class TLMethod_payments_getStarGiftActiveAuctions extends TLMethod<TL_payments.StarGiftActiveAuctions> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1513074355);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_payments.StarGiftActiveAuctions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments.StarGiftActiveAuctions.TLdeserialize(inputSerializedData, i, z);
    }
}
