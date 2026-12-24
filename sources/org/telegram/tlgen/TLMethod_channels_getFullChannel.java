package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_getFullChannel extends TLMethod<TLRPC.TL_messages_chatFull> {
    public TLRPC.InputChannel channel;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(141781513);
        this.channel.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_messages_chatFull deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_chatFull.TLdeserialize(inputSerializedData, i, z);
    }
}
