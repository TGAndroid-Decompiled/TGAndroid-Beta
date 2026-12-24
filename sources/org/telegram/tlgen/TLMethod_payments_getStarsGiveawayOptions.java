package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getStarsGiveawayOptions extends TLMethod<Vector<TL_stars.TL_starsGiveawayOption>> {
    @Override
    public Vector<TL_stars.TL_starsGiveawayOption> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new i1c((byte) 12));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1122042562);
    }
}
