package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public class TLMethod_stats_getStoryPublicForwards extends TLMethod<TL_stats.TL_publicForwards> {
    public int id;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1505526026);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_stats.TL_publicForwards deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stats.TL_publicForwards.TLdeserialize(inputSerializedData, i, z);
    }
}
