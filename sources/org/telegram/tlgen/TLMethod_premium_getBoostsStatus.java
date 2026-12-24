package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_premium_getBoostsStatus extends TLMethod<TL_stories.TL_premium_boostsStatus> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(70197089);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_stories.TL_premium_boostsStatus deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_premium_boostsStatus.TLdeserialize(inputSerializedData, i, z);
    }
}
