package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getUniqueStarGiftValueInfo extends TLMethod<TL_stars.UniqueStarGiftValueInfo> {
    public String slug;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1130737515);
        outputSerializedData.writeString(this.slug);
    }

    @Override
    public TL_stars.UniqueStarGiftValueInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.UniqueStarGiftValueInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
