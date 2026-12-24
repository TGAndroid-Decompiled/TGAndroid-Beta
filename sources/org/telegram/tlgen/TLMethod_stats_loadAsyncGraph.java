package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stats;
public class TLMethod_stats_loadAsyncGraph extends TLMethod<TL_stats.StatsGraph> {
    public int flags;
    public String token;
    public long x;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1646092192);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.token);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.x);
        }
    }

    @Override
    public TL_stats.StatsGraph deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stats.StatsGraph.TLdeserialize(inputSerializedData, i, z);
    }
}
