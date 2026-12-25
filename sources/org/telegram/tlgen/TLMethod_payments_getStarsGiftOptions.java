package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getStarsGiftOptions extends TLMethod<Vector<TL_stars.TL_starsGiftOption>> {
    private int flags;
    public TLRPC.InputUser user_id;

    @Override
    public Vector<TL_stars.TL_starsGiftOption> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new b0c((byte) 11));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-741774392);
        int i = this.flags;
        if (this.user_id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.user_id.serializeToStream(outputSerializedData);
        }
    }
}
