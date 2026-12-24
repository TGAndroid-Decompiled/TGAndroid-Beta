package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_premium_getBoostsList extends TLMethod<TL_stories.TL_premium_boostsList> {
    private int flags;
    public boolean gifts;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1626764896);
        int flag = TLObject.setFlag(this.flags, 1, this.gifts);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_stories.TL_premium_boostsList deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_premium_boostsList.TLdeserialize(inputSerializedData, i, z);
    }
}
