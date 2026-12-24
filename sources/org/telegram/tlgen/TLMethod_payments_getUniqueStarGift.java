package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getUniqueStarGift extends TLMethod<TL_stars.TL_payments_uniqueStarGift> {
    public String slug;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1583919758);
        outputSerializedData.writeString(this.slug);
    }

    @Override
    public TL_stars.TL_payments_uniqueStarGift deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_payments_uniqueStarGift.TLdeserialize(inputSerializedData, i, z);
    }
}
