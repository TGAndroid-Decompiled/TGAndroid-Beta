package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getStarsStatus extends TLMethod<TL_stars.StarsStatus> {
    private int flags;
    public TLRPC.InputPeer peer;
    public boolean ton;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1319744447);
        int flag = TLObject.setFlag(this.flags, 1, this.ton);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_stars.StarsStatus deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.StarsStatus.TLdeserialize(inputSerializedData, i, z);
    }
}
