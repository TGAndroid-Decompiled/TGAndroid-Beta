package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getStarGifts extends TLMethod<TL_stars.StarGifts> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1000983152);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TL_stars.StarGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarGifts.TLdeserialize(inputSerializedData, i, z);
    }
}
