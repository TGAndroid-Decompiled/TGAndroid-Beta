package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_editPhoto extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputChannel channel;
    public TLRPC.InputChatPhoto photo;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-248621111);
        this.channel.serializeToStream(outputSerializedData);
        this.photo.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
