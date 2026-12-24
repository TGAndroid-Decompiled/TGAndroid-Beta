package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_getChannelRecommendations extends TLMethod<TLRPC.messages_Chats> {
    public TLRPC.InputChannel channel;
    private int flags;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(631707458);
        int i = this.flags;
        if (this.channel != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.channel.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.messages_Chats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Chats.TLdeserialize(inputSerializedData, i, z);
    }
}
