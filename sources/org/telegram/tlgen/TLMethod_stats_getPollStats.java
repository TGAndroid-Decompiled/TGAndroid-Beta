package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public class TLMethod_stats_getPollStats extends TLMethod<TL_stats.TL_statsPollStats> {
    public boolean dark;
    private int flags;
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1031931288);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }

    @Override
    public TL_stats.TL_statsPollStats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stats.TL_statsPollStats.TLdeserialize(inputSerializedData, i, z);
    }
}
