package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_updates_getChannelDifference extends TLMethod<TLRPC.updates_ChannelDifference> {
    public TLRPC.InputChannel channel;
    public TLRPC.ChannelMessagesFilter filter;
    private int flags;
    public boolean force;
    public int limit;
    public int pts;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(51854712);
        int flag = TLObject.setFlag(this.flags, 1, this.force);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TLRPC.updates_ChannelDifference deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.updates_ChannelDifference.TLdeserialize(inputSerializedData, i, z);
    }
}
