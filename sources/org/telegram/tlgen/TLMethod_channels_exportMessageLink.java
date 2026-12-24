package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_exportMessageLink extends TLMethod<TLRPC.TL_exportedMessageLink> {
    public TLRPC.InputChannel channel;
    private int flags;
    public boolean grouped;
    public int id;
    public boolean thread;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-432034325);
        int flag = TLObject.setFlag(this.flags, 1, this.grouped);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.thread);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }

    @Override
    public TLRPC.TL_exportedMessageLink deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_exportedMessageLink.TLdeserialize(inputSerializedData, i, z);
    }
}
