package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_getMessageAuthor extends TLMethod<TLRPC.User> {
    public TLRPC.InputChannel channel;
    public int id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-320691994);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }

    @Override
    public TLRPC.User deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
    }
}
