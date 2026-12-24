package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public class TLMethod_stats_getBroadcastStats extends TLMethod<TL_stats.TL_broadcastStats> {
    public TLRPC.InputChannel channel;
    public boolean dark;
    private int flags;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1421720550);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_stats.TL_broadcastStats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stats.TL_broadcastStats.TLdeserialize(inputSerializedData, i, z);
    }
}
