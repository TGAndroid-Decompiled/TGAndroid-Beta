package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_withdrawStarGift extends TLMethod<TLRPC.Bool> {
    private int flags;
    public boolean keep_on_profile;
    public TL_stars.InputSavedStarGift stargift;
    public byte[] tmp_password;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-333434706);
        int flag = TLObject.setFlag(this.flags, 1, this.keep_on_profile);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.stargift.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.tmp_password);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
