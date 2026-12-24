package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_cancelStarGiftOnchainSale extends TLMethod<TL_stars.StarGiftOnchainSalePayload> {
    public String slug;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1571862214);
        outputSerializedData.writeString(this.slug);
    }

    @Override
    public TL_stars.StarGiftOnchainSalePayload deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarGiftOnchainSalePayload.TLdeserialize(inputSerializedData, i, z);
    }
}
