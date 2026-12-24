package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getStarGiftWithdrawalUrl extends TLMethod<TL_stars.starGiftWithdrawalUrl> {
    private int flags;
    public TL_stars.InputSavedStarGift stargift;
    public byte[] tmp_password;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-926252677);
        outputSerializedData.writeInt32(this.flags);
        this.stargift.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.tmp_password);
    }

    @Override
    public TL_stars.starGiftWithdrawalUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.starGiftWithdrawalUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
