package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_updatePaidMessagesPrice extends TLMethod<TLRPC.Updates> {
    public boolean broadcast_messages_allowed;
    public TLRPC.InputChannel channel;
    private int flags;
    public long send_paid_messages_stars;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1259483771);
        int flag = TLObject.setFlag(this.flags, 1, this.broadcast_messages_allowed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.send_paid_messages_stars);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
