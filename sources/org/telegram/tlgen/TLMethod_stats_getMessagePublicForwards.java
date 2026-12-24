package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public class TLMethod_stats_getMessagePublicForwards extends TLMethod<TL_stats.TL_publicForwards> {
    public TLRPC.InputChannel channel;
    public int limit;
    public int msg_id;
    public String offset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1595212100);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_stats.TL_publicForwards deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stats.TL_publicForwards.TLdeserialize(inputSerializedData, i, z);
    }
}
