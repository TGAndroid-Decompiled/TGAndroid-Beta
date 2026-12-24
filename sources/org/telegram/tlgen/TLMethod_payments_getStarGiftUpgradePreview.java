package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getStarGiftUpgradePreview extends TLMethod<TL_stars.starGiftUpgradePreview> {
    public long gift_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1667580751);
        outputSerializedData.writeInt64(this.gift_id);
    }

    @Override
    public TL_stars.starGiftUpgradePreview deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.starGiftUpgradePreview.TLdeserialize(inputSerializedData, i, z);
    }
}
