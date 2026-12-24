package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getSavedStarGift extends TLMethod<TL_stars.TL_payments_savedStarGifts> {
    public ArrayList<TL_stars.InputSavedStarGift> stargift = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1269456634);
        Vector.serialize(outputSerializedData, this.stargift);
    }

    @Override
    public TL_stars.TL_payments_savedStarGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_payments_savedStarGifts.TLdeserialize(inputSerializedData, i, z);
    }
}
