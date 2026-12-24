package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_payments;
public class TLMethod_payments_getStarGiftAuctionAcquiredGifts extends TLMethod<TL_payments.TL_StarGiftAuctionAcquiredGifts> {
    public long gift_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1805831148);
        outputSerializedData.writeInt64(this.gift_id);
    }

    @Override
    public TL_payments.TL_StarGiftAuctionAcquiredGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments.TL_StarGiftAuctionAcquiredGifts.TLdeserialize(inputSerializedData, i, z);
    }
}
