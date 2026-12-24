package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_cancelStarGiftOnchainOffer extends TLMethod<TL_stars.TL_payments_starGiftOnchainOfferTx> {
    public int offer_msg_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(470989500);
        outputSerializedData.writeInt32(this.offer_msg_id);
    }

    @Override
    public TL_stars.TL_payments_starGiftOnchainOfferTx deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_payments_starGiftOnchainOfferTx.TLdeserialize(inputSerializedData, i, z);
    }
}
