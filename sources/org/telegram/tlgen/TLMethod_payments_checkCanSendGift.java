package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_checkCanSendGift extends TLMethod<TL_stars.CheckCanSendGiftResult> {
    public long gift_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1060835895);
        outputSerializedData.writeInt64(this.gift_id);
    }

    @Override
    public TL_stars.CheckCanSendGiftResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.CheckCanSendGiftResult.TLdeserialize(inputSerializedData, i, z);
    }
}
